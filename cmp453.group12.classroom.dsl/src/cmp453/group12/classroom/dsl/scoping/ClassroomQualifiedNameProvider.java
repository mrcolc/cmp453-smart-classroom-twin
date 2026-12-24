package cmp453.group12.classroom.dsl.scoping;

import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;
import cmp453.group12.classroom.*;

public class ClassroomQualifiedNameProvider extends DefaultDeclarativeQualifiedNameProvider {
    QualifiedName qualifiedName(Classroom c) {
        return c.getId() != null ? QualifiedName.create(c.getId()) : null;
    }
    QualifiedName qualifiedName(Equipment e) {
        if (e.getId() == null) return null;
        if (e.eContainer() instanceof Classroom c && c.getId() != null) {
            return QualifiedName.create(c.getId(), e.getId());
        }
        return QualifiedName.create(e.getId());
    }
    QualifiedName qualifiedName(Course c) {
        return c.getCode() != null ? QualifiedName.create(c.getCode()) : null;
    }
    QualifiedName qualifiedName(NotificationService ns) {
        return ns.getName() != null ? QualifiedName.create(ns.getName()) : null;
    }
}