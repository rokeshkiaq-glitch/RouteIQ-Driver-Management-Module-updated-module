package utilities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import com.github.javafaker.Faker;

public class FakerUtils {
	
	private static final Faker faker=new Faker(new Locale("en-IND"));
	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	public static String getName() {
		return faker.name().fullName();
	}
	
	public static String getFirstName() {
		return faker.name().firstName();
	}
	
	public static String getLastName() {
		return faker.name().lastName();
	}
	
	public static String getEmail() {
		return "testuser" +System.currentTimeMillis()+ "@yopmail.com";
	}
	
	public static String getUniqueEmail() {
		return getEmail();
	}
	
	public static String getPhoneNumber() {
		return "9" +faker.number().digits(9);
	}

	public static String getAddress() {
		return faker.address().fullAddress();
	}
	
	public static String getStreetAddress() {
		return faker.address().streetAddress();
	}
	
	public static String getCity() {
		return faker.address().city();
	}
	
	public static String getState() {
		return faker.address().state();
	}
	
	public static String getZipCode() {
		return faker.address().zipCode();
		
	}
	
	public static String getCompanyName() {
		return faker.company().name();
	}
	
	public static String getJobTitle() {
		return faker.job().title();
	}
	
	public static String getAadhaarNumber() {
		return "9" + faker.number().digits(11);
	}
	
	public static String getLicenceNumber() {
		return faker.number().digits(10);
	}
	public static String getDateOfBirth() {
		return LocalDate.now().minusYears(faker.number().numberBetween(21, 50)).format(DATE_FORMAT);
	}
	public static String getExpiryDate() {
		return LocalDate.now().plusYears(faker.number().numberBetween(2, 10)).format(DATE_FORMAT);
	}
}
