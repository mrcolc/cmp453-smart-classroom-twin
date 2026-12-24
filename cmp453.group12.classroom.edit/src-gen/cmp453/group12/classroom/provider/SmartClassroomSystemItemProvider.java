/**
 */
package cmp453.group12.classroom.provider;

import cmp453.group12.classroom.ClassroomFactory;
import cmp453.group12.classroom.ClassroomPackage;
import cmp453.group12.classroom.SmartClassroomSystem;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IEditingDomainItemProvider;
import org.eclipse.emf.edit.provider.IItemLabelProvider;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.IItemPropertySource;
import org.eclipse.emf.edit.provider.IStructuredItemContentProvider;
import org.eclipse.emf.edit.provider.ITreeItemContentProvider;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemProviderAdapter;
import org.eclipse.emf.edit.provider.ViewerNotification;

/**
 * This is the item provider adapter for a {@link cmp453.group12.classroom.SmartClassroomSystem} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class SmartClassroomSystemItemProvider extends ItemProviderAdapter implements IEditingDomainItemProvider,
		IStructuredItemContentProvider, ITreeItemContentProvider, IItemLabelProvider, IItemPropertySource {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SmartClassroomSystemItemProvider(AdapterFactory adapterFactory) {
		super(adapterFactory);
	}

	/**
	 * This returns the property descriptors for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List<IItemPropertyDescriptor> getPropertyDescriptors(Object object) {
		if (itemPropertyDescriptors == null) {
			super.getPropertyDescriptors(object);

			addNamePropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Name feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addNamePropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_SmartClassroomSystem_name_feature"),
				getString("_UI_PropertyDescriptor_description", "_UI_SmartClassroomSystem_name_feature",
						"_UI_SmartClassroomSystem_type"),
				ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__NAME, true, false, false,
				ItemPropertyDescriptor.GENERIC_VALUE_IMAGE, null, null));
	}

	/**
	 * This specifies how to implement {@link #getChildren} and is used to deduce an appropriate feature for an
	 * {@link org.eclipse.emf.edit.command.AddCommand}, {@link org.eclipse.emf.edit.command.RemoveCommand} or
	 * {@link org.eclipse.emf.edit.command.MoveCommand} in {@link #createCommand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Collection<? extends EStructuralFeature> getChildrenFeatures(Object object) {
		if (childrenFeatures == null) {
			super.getChildrenFeatures(object);
			childrenFeatures.add(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__CLASSROOMS);
			childrenFeatures.add(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__COURSES);
			childrenFeatures.add(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__SIMULATION);
			childrenFeatures.add(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE);
			childrenFeatures.add(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES);
		}
		return childrenFeatures;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EStructuralFeature getChildFeature(Object object, Object child) {
		// Check the type of the specified child object and return the proper feature to use for
		// adding (see {@link AddCommand}) it as a child.

		return super.getChildFeature(object, child);
	}

	/**
	 * This returns SmartClassroomSystem.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/SmartClassroomSystem"));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean shouldComposeCreationImage() {
		return true;
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		String label = ((SmartClassroomSystem) object).getName();
		return label == null || label.length() == 0 ? getString("_UI_SmartClassroomSystem_type")
				: getString("_UI_SmartClassroomSystem_type") + " " + label;
	}

	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(SmartClassroomSystem.class)) {
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NAME:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__CLASSROOMS:
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__COURSES:
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION:
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE:
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, false));
			return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * This adds {@link org.eclipse.emf.edit.command.CommandParameter}s describing the children
	 * that can be created under this object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected void collectNewChildDescriptors(Collection<Object> newChildDescriptors, Object object) {
		super.collectNewChildDescriptors(newChildDescriptors, object);

		newChildDescriptors.add(createChildParameter(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__CLASSROOMS,
				ClassroomFactory.eINSTANCE.createClassroom()));

		newChildDescriptors.add(createChildParameter(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__COURSES,
				ClassroomFactory.eINSTANCE.createCourse()));

		newChildDescriptors.add(createChildParameter(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__SIMULATION,
				ClassroomFactory.eINSTANCE.createSimulation()));

		newChildDescriptors
				.add(createChildParameter(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE,
						ClassroomFactory.eINSTANCE.createNotificationService()));

		newChildDescriptors.add(createChildParameter(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES,
				ClassroomFactory.eINSTANCE.createAutomationRule()));
	}

	/**
	 * Return the resource locator for this item provider's resources.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		return ClassroomEditPlugin.INSTANCE;
	}

}
