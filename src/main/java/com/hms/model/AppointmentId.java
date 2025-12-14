package com.hms.model;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.Data;

/**
 * You create a class with @Embeddable, and use it as the PK with @EmbeddedId
 * 
 * the primary key = combination of multiple columns (like patientId + doctorId).
 */

@Embeddable
@Data
public class AppointmentId implements Serializable {

	/**
	 * Serializable is a marker interface in Java (in java.io package).
	 * 
	 * A marker interface means → it has no methods, but tells the JVM: “This object
	 * can be converted into a byte stream and restored back later.”
	 *  implements Serializable → allows Hibernate to cache / transfer keys
	 * 
	 * serialVersionUID → unique identifier for versioning
	 */
	private static final long serialVersionUID = 781057943462494794L;

	private Long patientId;
	private Long doctorId;

}
