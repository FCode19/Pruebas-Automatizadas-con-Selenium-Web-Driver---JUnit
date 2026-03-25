package com.mycompany.selenium;

import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQATest {

    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
    }

    // TC01
    @Test
    public void envioValido() {
        driver.findElement(By.id("userName")).sendKeys("gustavo");
        driver.findElement(By.id("userEmail")).sendKeys("gustavo@test.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Direccion 1");
        driver.findElement(By.id("permanentAddress")).sendKeys("Direccion 2");

        driver.findElement(By.id("submit")).click();

        Assert.assertTrue(driver.findElement(By.id("output")).isDisplayed());
    }

    // TC02
    @Test
    public void envioVacio() {
        driver.findElement(By.id("submit")).click();

        boolean existeOutput = driver.findElements(By.id("output")).size() > 0;

        if (existeOutput) {
            WebElement output = driver.findElement(By.id("output"));
            Assert.assertFalse("El output debería estar vacío o no visible", output.isDisplayed());
        } else {
            Assert.assertTrue(true); // correcto, no se generó resultado
        }
    }

    // TC03
    @Test
    public void emailInvalido() {
        WebElement email = driver.findElement(By.id("userEmail"));
        email.sendKeys("correo_invalido");

        driver.findElement(By.id("submit")).click();

        String clase = email.getAttribute("class");
        Assert.assertTrue(clase.contains("field-error"));
    }

    // TC04
    @Test
    public void validarNombre() {
        String nombre = "Luis";

        driver.findElement(By.id("userName")).sendKeys(nombre);
        driver.findElement(By.id("submit")).click();

        String resultado = driver.findElement(By.id("name")).getText();
        Assert.assertTrue(resultado.contains(nombre));
    }

    // TC05
    @Test
    public void validarDirecciones() {
        String dir1 = "Dir actual";
        String dir2 = "Dir permanente";

        driver.findElement(By.id("currentAddress")).sendKeys(dir1);
        driver.findElement(By.id("permanentAddress")).sendKeys(dir2);
        driver.findElement(By.id("submit")).click();

        Assert.assertTrue(driver.findElement(By.id("currentAddress")).isDisplayed());
    }

    // TC06
    @Test
    public void botonSubmit() {
        WebElement boton = driver.findElement(By.id("submit"));

        Assert.assertTrue(boton.isDisplayed());
        Assert.assertTrue(boton.isEnabled());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}