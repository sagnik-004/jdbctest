package model;

public class Student {

	private int id;
	private String name;
	private String email;
	private int age;
	private long mobile;

	public Student() {

	}

	public Student(String name, String email, int age, long mobile) {
		this.name = name;
		this.email = email;
		this.age = age;
		this.mobile = mobile;
	}

	public Student(int id, String name, String email, int age, long mobile) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.age = age;
		this.mobile = mobile;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}
}