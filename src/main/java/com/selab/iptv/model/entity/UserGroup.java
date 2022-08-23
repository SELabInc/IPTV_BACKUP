package com.selab.iptv.model.entity;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

@Getter
@Setter
@NoArgsConstructor
@Entity(name = "UserGroup")
public class UserGroup {

	@Id
	@Column(name = "Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "Name", unique = true)
	private String name;

	@Column(name = "Description")
	private String Description;

	@Column(name = "RegisterDate")
	@CreationTimestamp
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	private LocalDateTime registerDate;

	@Column(name = "Temp1")
	private String temp1;

	@Column(name = "Temp2")
	private String temp2;

	@Column(name = "Temp3")
	private String temp3;

	@OneToMany(mappedBy = "userGroup")
	@JsonIgnore
	@ToString.Exclude
	private List<User> userList;
	
	@OneToMany(mappedBy = "userGroup", fetch = FetchType.LAZY)
	@JsonIgnore
	@ToString.Exclude
	private List<UserGroupAuth> userGroupAuthList;
}
