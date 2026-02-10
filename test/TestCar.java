import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;
public class TestCar {

    //Objects to test
    Car volvo;
    Car saab;
    Scania scania;
    CarTransporter transporter;

    @BeforeEach
    void setUP() {
        volvo = new Volvo240();
        saab= new Saab95();
        scania = new Scania();
        transporter = new CarTransporter();
    }

    private void placeCarAtTransporter(Car car) {
        car.setX(transporter.getX());
        car.setY(transporter.getY());
    }

    //Testing that the constructor creates a car with correct settings
    @Test
    void testConstructorAndGetters() {
        assertEquals(4, volvo.getNrDoors());
        assertEquals(100, volvo.getEnginePower());
        assertEquals(Color.black, volvo.getColor());
        assertEquals("Volvo240", volvo.getmodelName());
        assertEquals(0, volvo.getCurrentSpeed());
        assertEquals(0, volvo.getX());
        assertEquals(0, volvo.getY());
    }

    //Tests that color can be changed
    @Test
    void testColor() {
        volvo.setColor(Color.PINK);
        assertEquals(Color.PINK, volvo.getColor());
    }

    //Tests startEngine and StopEngine
    @Test
    void TestStartAndStopEngine() {
        volvo.startEngine();
        assertEquals(0.1, volvo.getCurrentSpeed());

        volvo.stopEngine();
        assertEquals(0, volvo.getCurrentSpeed());
    }

    //Checks that start engine always sets speed to 0.1
    @Test
    void testEngineAlwaysSetsSpeed(){
        volvo.gas(1);
        volvo.startEngine();
        assertEquals(0.1, volvo.getCurrentSpeed());

    }
    //Checks that gas increases with valid input and that gas cant decrease speed
    @Test
    void testGasValid() {
        volvo.startEngine();
        double initialSpeed = volvo.getCurrentSpeed();

        volvo.gas(1);
        assertTrue(initialSpeed < volvo.getCurrentSpeed());

        double inSpeed = volvo.getCurrentSpeed();
        volvo.gas(0.1);
        assertFalse(inSpeed > volvo.getCurrentSpeed());
    }


    // Checks that gas rejects invalid inputs
    @Test
    void testGasInvalid1(){
        volvo.startEngine();
        assertThrows(
                IllegalArgumentException.class, () -> volvo.gas(2));
    }
    @Test
    void testGasInvalid() {
        volvo.startEngine();
        assertThrows(
                IllegalArgumentException.class, () -> volvo.gas(-1));
    }

    //Checks that speed never exceeds engine power
    @Test
    void testNotExceedingEnginePower(){
        volvo.startEngine();
        for (int i = 0; i < 100; i++) volvo.gas(1);
        assertTrue(volvo.getEnginePower() >= volvo.getCurrentSpeed());
    }
    // Checks that brake reduces speed
    @Test
    void testBrake() {
        volvo.startEngine();
        volvo.gas(1);

        double initialSpeed = volvo.getCurrentSpeed();
        volvo.brake(1);

        assertTrue(volvo.getCurrentSpeed() < initialSpeed);
    }

    //Checks that brake rejects invalid input
    @Test
    void testBrakesInvalid(){
        assertThrows(
                IllegalArgumentException.class,
                () -> volvo.brake(-1));

        assertThrows(
                IllegalArgumentException.class,
                () -> volvo.brake(2));
    }

    //Checks that speed never becomes negative
    @Test
    void testBrakesStopsAtZero() {
        volvo.startEngine();
        for (int i = 0; i < 100; i++) volvo.brake(1);
        assertEquals(0, volvo.getCurrentSpeed());
    }

    //Checks movement to different directions
    @Test
    void testMoveUP() {
        volvo.startEngine();
        volvo.gas(1);
        double intY = volvo.getY();
        volvo.move();
        assertTrue(volvo.getY() > intY);
    }

    @Test
    void testMoveRight() {
        volvo.startEngine();
        volvo.gas(1);
        volvo.turnRight();
        double intX = volvo.getX();
        volvo.move();
        assertTrue(volvo.getX() > intX);}

    @Test
    void testMoveDown() {
        volvo.startEngine();
        volvo.gas(1);
        volvo.turnRight();
        volvo.turnRight();
        double intY = volvo.getY();
        volvo.move();
        assertTrue(volvo.getY() < intY);}


    @Test
    void testMoveLeft() {
        volvo.startEngine();
        volvo.turnLeft();
        volvo.gas(1);
        double intX = volvo.getX();
        volvo.move();
        assertTrue(volvo.getX() < intX);
    }

    //Checks that 4 left/right turns reset direction (default is UP)
    @Test
    void testRightCycle() {
        volvo.turnRight();
        volvo.turnRight();
        volvo.turnRight();
        volvo.turnRight();
        volvo.startEngine();
        volvo.gas(1);
        double intY = volvo.getY();
        volvo.move();
        assertTrue(volvo.getY() > intY);
    }

    @Test
    void testLeftCycle(){
        volvo.turnLeft();
        volvo.turnLeft();
        volvo.turnLeft();
        volvo.turnLeft();

        volvo.startEngine();
        volvo.gas(1);
        double intY = volvo.getY();
        volvo.move();
        assertTrue(volvo.getY() > intY);
    }

    //Checks that turbo increases speed
    @Test
    void testSaabTurboON() {
        Saab95 saab = new Saab95();
        saab.startEngine();
        saab.gas(1);

        double noTurbo = saab.getCurrentSpeed();

        saab.setTurboOn();
        saab.gas(1);
        assertTrue(noTurbo < saab.getCurrentSpeed());
    }

    //Checks that turbo off gives lower speed
    @Test
    void testSaabTurboOFF() {
        Saab95 saab = new Saab95();
        saab.startEngine();
        saab.setTurboOn();
        saab.gas(1);
        double turboSpeed = saab.getCurrentSpeed();

        saab.stopEngine();
        saab.setTurboOff();
        saab.startEngine();
        saab.gas(1);
        double noTurboSpeed = saab.getCurrentSpeed();

        assertTrue(turboSpeed > noTurboSpeed);
    }

    //Checks volvo speed factor
    @Test
    void testVolvoSpeedFactor() {
        Volvo240 volvo = new Volvo240();
        volvo.startEngine();

        double speed1 = volvo.getCurrentSpeed();
        volvo.gas(1);
        double speed2 = volvo.getCurrentSpeed();

        double actIncrease = speed2 - speed1;
        double expIncrease = volvo.getEnginePower() * 0.01 * 1.25;
        assertEquals(expIncrease, actIncrease, 0.0001);
    }

    //sanity check for speed
    @Test
    void testSanity() {
        //fails because gas still works even when engine is off
        volvo.startEngine();
        volvo.gas(0.5);
        volvo.stopEngine();
        double intSpeed = volvo.getCurrentSpeed();
        volvo.gas(1);
        assertEquals(intSpeed, volvo.getCurrentSpeed());

    }

    // the angle of flatbed should only stay in 0-70 degree
    @Test
    void flankBedRange(){
        double degree = scania.getFlak();
        if( degree < 0 || degree > 70.0){
            assertThrows(IllegalArgumentException.class,() -> scania.raiseFlak(80));
        }
    }
    // the flatbed cannot raise when the truck is driving
    @Test
    void flankBedCondition(){
        double speed = scania.getCurrentSpeed();
        if( speed > 0 ){
            assertThrows(IllegalArgumentException.class, () ->  scania.raiseFlak(10));
    }
    }
    // the truck cannot drive when the flatbed is up
    @Test
    void cantDriveIfRaise(){
        double degree = scania.getFlak();
        if( degree > 0){
            assertThrows(IllegalArgumentException.class, () -> scania.gas(1));
        }
    }

    @Test
    void testCannotLoadWhenRampUp() {
        placeCarAtTransporter(volvo);
        assertThrows(IllegalStateException.class,() ->transporter.unloadCar());
    }

    @Test
    void testLoadAndUnloadWhenRampDown () {
        transporter.lowerRamp();

        placeCarAtTransporter(volvo);

        transporter.loadCar(volvo);
        Car unloaded = transporter.unloadCar();

        assertEquals(volvo, unloaded);
    }

    @Test
    void testCannotLoadMoreThanMaxCars() {
        transporter.lowerRamp();
        placeCarAtTransporter(volvo);
        placeCarAtTransporter(saab);

        transporter.loadCar(volvo);
        transporter.loadCar(saab);

        Car extraCar = new Volvo240();
        placeCarAtTransporter(extraCar);

        // Loading extra car should throw exception
        assertThrows(IllegalStateException.class, () -> transporter.loadCar(extraCar));

        // Unload in LIFO order
        assertEquals(saab, transporter.unloadCar());
        assertEquals(volvo, transporter.unloadCar());

        // Transporter empty: unloading throws
        assertThrows(IllegalStateException.class, () -> transporter.unloadCar());

    }

    @Test
    void testCannotLoadAnotherCarTransporter() {
        transporter.lowerRamp();

        CarTransporter otherTransporter = new CarTransporter();
        otherTransporter.setX(transporter.getX());
        otherTransporter.setY(transporter.getY());

        assertThrows(IllegalStateException.class, () ->transporter.loadCar(otherTransporter));

    }

    @Test
    void testLoadedCarsMoveWithTransporter() {
        transporter.lowerRamp();
        placeCarAtTransporter(volvo);

        transporter.loadCar(volvo);

        transporter.raiseRamp();
        transporter.startEngine();
        transporter.gas(1);
        transporter.move();

        assertEquals(transporter.getX(), volvo.getX());
        assertEquals(transporter.getY(),volvo.getY());

    }

    @Test
    void testUnloadIsLastInFirstOut() {
        transporter.lowerRamp();
        placeCarAtTransporter(volvo);
        placeCarAtTransporter(saab);

        transporter.loadCar(volvo);
        transporter.loadCar(saab);

        //Last in, first out
        assertEquals(saab, transporter.unloadCar());
        assertEquals(volvo, transporter.unloadCar());
    }
}

