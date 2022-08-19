package com.selab.webexample.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.selab.webexample.model.bean.Auth;
import lombok.*;

import javax.persistence.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity(name = "UserGroupAuth")
public class UserGroupAuth {

	@Id
	@Column(name = "Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "UserGroupId")
	@ToString.Exclude
	@JsonIgnore
	private UserGroup userGroup;
	
	@Column(name = "Auth")
	@Enumerated(EnumType.STRING)
	private Auth auth;
}
