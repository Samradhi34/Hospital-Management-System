package com.hms.entity;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Getter
@Setter
@Entity
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, length = 100) // nullable = false-> means it is required feild
	private String name;

	/**
	 *  One department have one headDoctor - Owing side — the one that controls the
	 *  -foreign key in the database
	 */

	/**
	 *  Department automatically creates a join column using one to one Association relationship
	 */
	@OneToOne 
	private Doctor headDoctor;

	/**
	   Many department as many doctors
	   
	 * We kept it in SET (coz every doctor is unique), also we are initializing it
	 * "new HashSet<>()" so that set can't be null
	 * 
	 * IN manyTOmany mapping we have , by defaults creates a join table - having PK
	 * & FK feilds
	 * 
	 */

	/**
	 * @ManyToMany creates a join table in DB. One entity can have a collection of
	 *             another entity, and vice versa. You need to define owning side
	 *             (@JoinTable) and inverse side (mappedBy).
	 */
	
	@ManyToMany
	@JoinTable(name = "my_dpt_doctors", joinColumns = @JoinColumn(name = "dpt_id"), // 1st column in join table - FK for 
	
			inverseJoinColumns = @JoinColumn(name = "doctor_id") // 2nd column in join table - FK for Doctor
	
	)
	private Set<Doctor> doctors;

}
