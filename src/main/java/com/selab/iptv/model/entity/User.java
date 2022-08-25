package com.selab.iptv.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.selab.iptv.util.ValidationPattern;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "User")
@DynamicInsert
@NamedEntityGraphs({
        @NamedEntityGraph(name = "joinUserGroup", attributeNodes = {
                @NamedAttributeNode("userGroup")
        }),
        @NamedEntityGraph(name = "joinUserAuth",
                attributeNodes = {
                        @NamedAttributeNode(value = "userGroup", subgraph = "joinUserAuth.userGroupAuthList")
                },
                subgraphs = {
                        @NamedSubgraph(name = "joinUserAuth.userGroupAuthList", attributeNodes = {
                                @NamedAttributeNode("userGroupAuthList")
                        })
                }
        )
})
public class User {

    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Username", unique = true)
    private String username;

    @Column(name = "Password")
    private String password;

    @Column(name = "Name")
    private String name;

    @Column(name = "Contact")
    private String contact;

    @Column(name = "Approval")
    private Long approval;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UserGroupId")
    @ToString.Exclude
    private UserGroup userGroup;

    @Column(name = "RegisterDate")
    @CreationTimestamp
    @DateTimeFormat(iso = ISO.DATE_TIME)
    private LocalDateTime registerDate;

    @Column(name = "Description")
    private String description;

    @Column(name = "Temp1")
    private String temp1;

    @Column(name = "Temp2")
    private String temp2;

    @Column(name = "Temp3")
    private String temp3;

    @Column(name = "Enabled")
    @ColumnDefault("1")
    private Boolean enabled;

    @Column(name = "AccountNonExpired")
    @ColumnDefault("1")
    private Boolean accountNonExpired;

    @Column(name = "AccountNonLocked")
    @ColumnDefault("1")
    private Boolean accountNonLocked;

    @Column(name = "CredentialsNonExpired")
    @ColumnDefault("1")
    private Boolean credentialsNonExpired;

    @Transient
    @JsonIgnore
    private static final int MAX_NAME_LENGTH = 15;

    @Transient
    @JsonIgnore
    private static final int MIN_NAME_LENGTH = 5;

    @Transient
    @JsonIgnore
    private static final int MAX_PASSWORD_LENGTH = 21;

    @Transient
    @JsonIgnore
    private static final int MIN_PASSWORD_LENGTH = 5;

    public User(String username, String password, UserGroup group) {
        this.username = username;
        this.password = password;
        this.userGroup = group;
        this.enabled = Boolean.TRUE;
        this.accountNonExpired = Boolean.TRUE;
        this.accountNonLocked = Boolean.TRUE;
        this.credentialsNonExpired = Boolean.TRUE;
    }

    @Transient
    public boolean isValid() {

        return isValidName(this.username) &&
                isValidPassword(this.password);
    }

    @Transient
    public static boolean isValidName(String name) {
        int nameLength = name.length();

        return nameLength >= MIN_NAME_LENGTH &&
                nameLength <= MAX_NAME_LENGTH &&
                ValidationPattern.NON_WORLD_CHARACTER.matcher(name).matches();
    }

    @Transient
    public static boolean isValidPassword(String password) {
        int passwordLength = password.length();

        return passwordLength >= MIN_PASSWORD_LENGTH &&
                passwordLength <= MAX_PASSWORD_LENGTH;
    }

    public void setUserGroup(UserGroup userGroup) {
    }

    public void setUsername(String exist_user_name) {
    }
}