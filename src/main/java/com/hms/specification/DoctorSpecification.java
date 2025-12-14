package com.hms.specification;

import org.springframework.data.jpa.domain.Specification;

import com.hms.entity.Doctor;

/**
 * A Specification is like a filter builder that helps 
 * we create dynamic database queries.
 * 
 * -reusable queries without writing dozens of repository methods.
 * 
 * -Specification = Dynamic Query Filter
 */

public class DoctorSpecification {

	// Search doctors whose specialization == given specialization
	public static Specification<Doctor> hasSpecification(String specialization) {
		return (root, query, cb) -> (specialization == null || specialization.isBlank()) ? null
				: cb.equal(cb.lower(root.get("specialization")), specialization.toLowerCase());
	}

	// Search doctors whose name contains given text
	public static Specification<Doctor> hasNameLike(String name) {
		return (root, query, cb) -> (name == null || name.isBlank()) ? null
				: cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
	}

	// Search doctors whose email == given email
	public static Specification<Doctor> hasEmail(String email) {
		return (root, query, cb) -> (email == null || email.isBlank()) ? null
				: cb.equal(cb.lower(root.get("email")), "%" + email.toLowerCase() + "%");
	}

	// Experience filter (greater than or equal)
	public static Specification<Doctor> hasExperience(Integer experience) {
		return (root, query, cb) -> (experience == null) ? null
				: cb.greaterThanOrEqualTo(root.get("experience"), experience);
	}

}
