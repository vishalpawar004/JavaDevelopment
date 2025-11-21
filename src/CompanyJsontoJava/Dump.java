package CompanyJsontoJava;

public class Dump {
	String name;
	String Language;
	String Id;
	String Bio;
	double version;
		
	Dump(){}
	public Dump(String name, String language, String id, String bio, double version) {
		
		this.name = name;
		Language = language;
		Id = id;
		Bio = bio;
		this.version = version;
	}
	
	
	@Override
	public String toString() {
		return "Dump [name=" + name + ", Language=" + Language + ", Id=" + Id + ", Bio=" + Bio + ", version=" + version
				+ "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLanguage() {
		return Language;
	}
	public void setLanguage(String language) {
		Language = language;
	}
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public String getBio() {
		return Bio;
	}
	public void setBio(String bio) {
		Bio = bio;
	}
	public double getVersion() {
		return version;
	}
	public void setVersion(double version) {
		this.version = version;
	}
	

}
