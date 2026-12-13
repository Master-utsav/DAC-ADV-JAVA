package org.utsav.web.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;


@Entity
@Table(name = "user")
@NamedQueries({
    @NamedQuery(
        name = "User.findByUsernameAndPassword", 
        query = "SELECT objUser FROM User objUser WHERE (objUser.userName = ?1 OR objUser.email = ?2) AND objUser.password = ?3"
    ),
    @NamedQuery(
        name = "User.findAll", 
        query = "SELECT objUser FROM User objUser"
    ),
    @NamedQuery(
        name = "User.findById", 
        query = "SELECT objUser FROM User objUser WHERE objUser.userId = ?1"
    )
})

public class User implements Serializable {

	private static final long serialVersionUID = 5118784693724982971L;
	
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "userid")
	int userId;
	
	@Column(name = "username")
	String userName;
	
	@Column(name = "email")
	String email;
	
	@Column(name = "role")
	String role;
	
	@Column(name = "password")
	String password;
	
	@Column(name = "createdat", updatable = false)
	@CreationTimestamp
	Timestamp createdAt;
	
	public User() {
		
	}
	
	public User(int userId, String userName, String email, String role) {
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		this.role = role;
	}
	
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Timestamp getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
}