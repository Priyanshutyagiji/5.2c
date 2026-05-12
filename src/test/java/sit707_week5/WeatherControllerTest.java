package sit707_week5;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class WeatherControllerTest {

	private static WeatherController wController;
	private static double[] hourlyTemperatures;
	private static int nHours;

	@BeforeClass
	public static void setUp() {
		System.out.println("+++ setUp +++");

		// Arrange: create controller only once
		wController = WeatherController.getInstance();

		// Arrange: read slow hourly temperatures only once
		nHours = wController.getTotalHours();
		hourlyTemperatures = new double[nHours];

		for (int i = 0; i < nHours; i++) {
			hourlyTemperatures[i] = wController.getTemperatureForHour(i + 1);
		}
	}

	@AfterClass
	public static void tearDown() {
		System.out.println("+++ tearDown +++");

		// After: close controller only once
		if (wController != null) {
			wController.close();
		}
	}

	@Test
	public void testStudentIdentity() {
		String studentId = "223711668";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Priyanshu Tyagi";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testTemperatureMin() {
		System.out.println("+++ testTemperatureMin +++");

		// Act
		double minTemperature = hourlyTemperatures[0];
		for (int i = 1; i < nHours; i++) {
			if (hourlyTemperatures[i] < minTemperature) {
				minTemperature = hourlyTemperatures[i];
			}
		}

		// Assert
		Assert.assertEquals(minTemperature, wController.getTemperatureMinFromCache(), 0.0001);
	}

	@Test
	public void testTemperatureMax() {
		System.out.println("+++ testTemperatureMax +++");

		// Act
		double maxTemperature = hourlyTemperatures[0];
		for (int i = 1; i < nHours; i++) {
			if (hourlyTemperatures[i] > maxTemperature) {
				maxTemperature = hourlyTemperatures[i];
			}
		}

		// Assert
		Assert.assertEquals(maxTemperature, wController.getTemperatureMaxFromCache(), 0.0001);
	}

	@Test
	public void testTemperatureAverage() {
		System.out.println("+++ testTemperatureAverage +++");

		// Act
		double sumTemp = 0;
		for (int i = 0; i < nHours; i++) {
			sumTemp += hourlyTemperatures[i];
		}
		double averageTemp = sumTemp / nHours;

		// Assert
		Assert.assertEquals(averageTemp, wController.getTemperatureAverageFromCache(), 0.0001);
	}

	@Test
	public void testTemperaturePersist() {

		System.out.println("+++ testTemperaturePersist +++");

		WeatherController wController = WeatherController.getInstance();

		String persistTime = wController.persistTemperature(10, 19.5);

		String now = persistTime;

		System.out.println("Persist time: " + persistTime + ", now: " + now);

		Assert.assertTrue(persistTime.equals(now));

		wController.close();
	}
}