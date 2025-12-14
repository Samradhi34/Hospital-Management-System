package com.hms.model;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

/**
 * @Embeddable → To create a composite key class
 * This class is not an entity itself, but it can be embedded inside another
 * entity.”
 */

@Embeddable
public class Address implements Serializable{
	
	private static final long serialVersionUID = 2652785980272087528L;
	/**
	 * Suppose we want to store an Address for PatientEntity
	 */
	
	private String street;
	private String city;
	private String state;
	private String pincode;
	

}
