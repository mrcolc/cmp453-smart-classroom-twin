import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Minimal JSON reader, so that the simulator needs no external library.
 * Objects become Map, arrays become List, numbers become Double.
 */
public class JsonParser {
	private final String text;
	private int pos;

	private JsonParser(String text) {
		this.text = text;
	}

	public static Object parse(String text) {
		JsonParser parser = new JsonParser(text);
		Object value = parser.readValue();
		parser.skipWhitespace();
		if (parser.pos != text.length()) {
			throw parser.error("unexpected text after the JSON value");
		}
		return value;
	}

	private Object readValue() {
		skipWhitespace();
		if (pos >= text.length()) {
			throw error("unexpected end of file");
		}
		switch (text.charAt(pos)) {
			case '{': return readObject();
			case '[': return readArray();
			case '"': return readString();
			default: return readLiteral();
		}
	}

	private Map<String, Object> readObject() {
		Map<String, Object> object = new LinkedHashMap<>();
		expect('{');
		if (tryRead('}')) {
			return object;
		}
		do {
			skipWhitespace();
			String key = readString();
			expect(':');
			object.put(key, readValue());
		} while (tryRead(','));
		expect('}');
		return object;
	}

	private List<Object> readArray() {
		List<Object> array = new ArrayList<>();
		expect('[');
		if (tryRead(']')) {
			return array;
		}
		do {
			array.add(readValue());
		} while (tryRead(','));
		expect(']');
		return array;
	}

	private String readString() {
		expect('"');
		StringBuilder result = new StringBuilder();
		while (pos < text.length()) {
			char c = text.charAt(pos++);
			if (c == '"') {
				return result.toString();
			}
			if (c != '\\') {
				result.append(c);
				continue;
			}
			if (pos >= text.length()) {
				break;
			}
			char escaped = text.charAt(pos++);
			switch (escaped) {
				case 'n': result.append('\n'); break;
				case 't': result.append('\t'); break;
				case 'r': result.append('\r'); break;
				case 'b': result.append('\b'); break;
				case 'f': result.append('\f'); break;
				case 'u':
					if (pos + 4 > text.length()) {
						throw error("incomplete unicode escape");
					}
					result.append((char) Integer.parseInt(text.substring(pos, pos + 4), 16));
					pos += 4;
					break;
				default: result.append(escaped);
			}
		}
		throw error("string is not closed");
	}

	private Object readLiteral() {
		int start = pos;
		while (pos < text.length() && ",]} \t\r\n".indexOf(text.charAt(pos)) < 0) {
			pos++;
		}
		String literal = text.substring(start, pos);
		switch (literal) {
			case "null": return null;
			case "true": return Boolean.TRUE;
			case "false": return Boolean.FALSE;
			default:
				try {
					return Double.valueOf(literal);
				} catch (NumberFormatException e) {
					throw error("unexpected value '" + literal + "'");
				}
		}
	}

	private void skipWhitespace() {
		while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) {
			pos++;
		}
	}

	private boolean tryRead(char c) {
		skipWhitespace();
		if (pos < text.length() && text.charAt(pos) == c) {
			pos++;
			return true;
		}
		return false;
	}

	private void expect(char c) {
		if (!tryRead(c)) {
			throw error("expected '" + c + "'");
		}
	}

	private IllegalArgumentException error(String message) {
		int end = Math.min(pos, text.length());
		long line = text.substring(0, end).chars().filter(ch -> ch == '\n').count() + 1;
		return new IllegalArgumentException("Invalid JSON at line " + line + ": " + message);
	}
}
