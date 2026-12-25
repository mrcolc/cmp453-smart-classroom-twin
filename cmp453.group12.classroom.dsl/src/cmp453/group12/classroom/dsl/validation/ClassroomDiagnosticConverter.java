package cmp453.group12.classroom.dsl.validation;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.xtext.diagnostics.Severity;
import org.eclipse.xtext.validation.DiagnosticConverterImpl;

public class ClassroomDiagnosticConverter extends DiagnosticConverterImpl {

	@Override
	protected Severity getSeverity(Diagnostic diagnostic) {
		if (diagnostic.getSeverity() == Diagnostic.WARNING
				&& diagnostic.getMessage() != null
				&& diagnostic.getMessage().contains("constraint is violated")) {
			return Severity.ERROR;
		}
		return super.getSeverity(diagnostic);
	}
}