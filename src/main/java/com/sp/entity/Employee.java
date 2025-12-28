package com.sp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Table(name = "EMP_MGMT_TAB")
public class Employee {
	@Id
	@SequenceGenerator(name = "gen1", sequenceName = "EMP_ID_SEQ", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	private Long empId;
	@NonNull
	@Column(name = "EMPOLYEE_NAME", length = 30)
	private String empName;
	@NonNull
	@Column(name = "EMPOLYEE_ADDRS", length = 30)
	private String addrs;
	@NonNull
	@Column(name = "EMPOLYEE_SALARY")
	private Double salary;
}
