package semester1.practice1;

import java.util.Arrays;
import java.util.Locale;

public class Practice10 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        runBlock1();
        runBlock2();
        runBlock3();
        runBlock4();
        runBlock5();
    }

    // Блок 1 (Завдання 1-8)
    private static void runBlock1() {
        System.out.println("=== Блок 1 (Завдання 1-8) ===");

        // Завдання 1
        PaymentInstrument[] payments = {
                new BankCardInstrument("Іван Петренко"),
                new CryptoTokenInstrument("Олена Коваль", 35.0),
                new IbanDirectInstrument("ТОВ 'ТехноСвіт'")
        };
        double sum1 = 0;
        for (PaymentInstrument p : payments) sum1 += p.processPayment(10000.0);
        System.out.printf("Завдання 1: %.2f%n", sum1);

        // Завдання 2
        Shape2D[] shapes = {new CircleShape(3.0), new RectangleShape(4.0, 7.0), new EquilateralTriangleShape(6.0)};
        Shape2D maxS = findMaxAreaShape(shapes);
        System.out.printf("Завдання 2: %s S=%.2f P=%.2f%n", maxS.getClass().getSimpleName(), maxS.getArea(), maxS.getPerimeter());

        // Завдання 3
        VectorMathOverload vmo = new VectorMathOverload();
        BinaryOperation[] ops = {new AddOp(), new MultiplyOp(), new HypotenuseOp()};
        System.out.printf("Завдання 3: %.2f %.2f %.2f | %.2f %.2f %.2f%n",
                vmo.norm(-5.0), vmo.norm(3.0, 4.0), vmo.norm(new double[]{1.0, 2.0, 2.0}),
                ops[0].apply(3.0, 4.0), ops[1].apply(3.0, 4.0), ops[2].apply(3.0, 4.0));

        // Завдання 4
        broadcastAlert(new NotificationSender[]{
                new EmailSender("user@mail.ua", "Info"), new SmsSender("0501234567"), new TelegramBotSender("alert_channel")
        }, "System check");

        // Завдання 5
        ShippingTariff[] tariffs = {new RoadTruckTariff(), new AirCargoTariff(), new RailFreightTariff()};
        ShippingTariff bestT = tariffs[0];
        for (ShippingTariff t : tariffs) if (t.calculateCost(250, 600) < bestT.calculateCost(250, 600)) bestT = t;
        System.out.printf("Завдання 5: %s %.2f%n", bestT.getClass().getSimpleName(), bestT.calculateCost(250, 600));

        // Завдання 6
        DifferentiableFunction[] fns = {new QuadraticParabola(2, -3, 1), new NaturalLogFunction(5), new ExponentialGrowth(2, 0.5)};
        for (DifferentiableFunction fn : fns)
            System.out.printf("Завдання 6 (%s): f(2)=%.4f f'(2)=%.4f%n", fn.getClass().getSimpleName(), fn.f(2.0), fn.derivativeAt(2.0));

        // Завдання 7
        UiWidget[] widgets = {new ButtonWidget("b1", 100, 30, "OK"), new TextInputWidget("i1", 150, 30, "Input"), new ProgressBarWidget("p1", 200, 20, 50)};
        StringBuilder html = new StringBuilder();
        for (UiWidget w : widgets) html.append(w.renderHtml());
        System.out.println("Завдання 7: " + html);

        // Завдання 8
        IndustrialAsset[] assets = {new LinearDepreciationAsset("Lathe", 10000, 5), new DecliningBalanceAsset("PC", 5000, 5, 0.2)};
        double bookVal = 0;
        for (IndustrialAsset a : assets) bookVal += a.getBookValueAfterYears(3);
        System.out.printf("Завдання 8: %.2f%n", bookVal);
    }

    // Завдання 1
    static abstract class PaymentInstrument {
        protected final String payerName;
        PaymentInstrument(String payerName) { this.payerName = payerName; }
        public abstract double calculateFee(double amount);
        public double processPayment(double amount) { return amount + calculateFee(amount); }
    }
    static class BankCardInstrument extends PaymentInstrument {
        BankCardInstrument(String n) { super(n); }
        public double calculateFee(double amount) { return amount * 0.015 + 5.0; }
    }
    static class CryptoTokenInstrument extends PaymentInstrument {
        private final double gasFeeUah;
        CryptoTokenInstrument(String n, double g) { super(n); this.gasFeeUah = g; }
        public double calculateFee(double amount) { return gasFeeUah; }
    }
    static class IbanDirectInstrument extends PaymentInstrument {
        IbanDirectInstrument(String n) { super(n); }
        public double calculateFee(double amount) { return amount <= 50000 ? 0.0 : amount * 0.005; }
    }

    // Завдання 2
    static abstract class Shape2D {
        public abstract double getArea();
        public abstract double getPerimeter();
    }
    static class CircleShape extends Shape2D {
        final double r;
        CircleShape(double r) { this.r = r; }
        public double getArea() { return Math.PI * r * r; }
        public double getPerimeter() { return 2 * Math.PI * r; }
        public double getDiameter() { return 2 * r; }
    }
    static class RectangleShape extends Shape2D {
        final double a, b;
        RectangleShape(double a, double b) { this.a = a; this.b = b; }
        public double getArea() { return a * b; }
        public double getPerimeter() { return 2 * (a + b); }
        public double getDiagonal() { return Math.hypot(a, b); }
        public boolean isSquare() { return Double.compare(a, b) == 0; }
    }
    static class EquilateralTriangleShape extends Shape2D {
        final double a;
        EquilateralTriangleShape(double a) { this.a = a; }
        public double getArea() { return Math.sqrt(3) / 4.0 * a * a; }
        public double getPerimeter() { return 3 * a; }
    }
    public static Shape2D findMaxAreaShape(Shape2D[] shapes) {
        Shape2D max = shapes[0];
        for (Shape2D s : shapes) if (s.getArea() > max.getArea()) max = s;
        return max;
    }

    // Завдання 3
    static class VectorMathOverload {
        double norm(double x) { return Math.abs(x); }
        double norm(double x, double y) { return Math.hypot(x, y); }
        double norm(double[] v) {
            double s = 0;
            for (double x : v) s += x * x;
            return Math.sqrt(s);
        }
    }
    static abstract class BinaryOperation { public abstract double apply(double a, double b); }
    static class AddOp extends BinaryOperation { public double apply(double a, double b) { return a + b; } }
    static class MultiplyOp extends BinaryOperation { public double apply(double a, double b) { return a * b; } }
    static class HypotenuseOp extends BinaryOperation { public double apply(double a, double b) { return Math.hypot(a, b); } }

    // Завдання 4
    static class NotificationSender {
        protected final String recipient;
        NotificationSender(String recipient) { this.recipient = recipient; }
        public String send(String message) { return recipient + ": " + message; }
    }
    static class EmailSender extends NotificationSender {
        final String subj;
        EmailSender(String r, String subj) { super(r); this.subj = subj; }
        public String send(String message) { return "Email[" + subj + "] " + recipient + ": " + message; }
    }
    static class SmsSender extends NotificationSender {
        SmsSender(String r) { super(r); }
        public String send(String message) { return "SMS " + recipient + ": " + (message.length() > 70 ? message.substring(0, 70) : message); }
    }
    static class TelegramBotSender extends NotificationSender {
        TelegramBotSender(String r) { super(r); }
        public String send(String message) { return "TG [" + recipient + "]: " + message; }
    }
    public static void broadcastAlert(NotificationSender[] senders, String alertText) {
        for (NotificationSender s : senders) System.out.println("Завдання 4: " + s.send(alertText));
    }

    // Завдання 5
    static abstract class ShippingTariff { public abstract double calculateCost(double weightKg, double distanceKm); }
    static class RoadTruckTariff extends ShippingTariff { public double calculateCost(double w, double d) { return 15.0 * d + 2.5 * w; } }
    static class AirCargoTariff extends ShippingTariff { public double calculateCost(double w, double d) { return 45.0 * d + 18.0 * w + 500.0; } }
    static class RailFreightTariff extends ShippingTariff { public double calculateCost(double w, double d) { return 1200.0 + 4.0 * d + 0.8 * w; } }

    // Завдання 6
    static abstract class DifferentiableFunction {
        public abstract double f(double x);
        public double derivativeAt(double x) {
            double h = 1e-5;
            return (f(x + h) - f(x - h)) / (2 * h);
        }
    }
    static class QuadraticParabola extends DifferentiableFunction {
        final double a, b, c;
        QuadraticParabola(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
        public double f(double x) { return a * x * x + b * x + c; }
    }
    static class NaturalLogFunction extends DifferentiableFunction {
        final double k;
        NaturalLogFunction(double k) { this.k = k; }
        public double f(double x) { return k * Math.log(x); }
    }
    static class ExponentialGrowth extends DifferentiableFunction {
        final double a, l;
        ExponentialGrowth(double a, double l) { this.a = a; this.l = l; }
        public double f(double x) { return a * Math.exp(l * x); }
    }

    // Завдання 7
    static abstract class UiWidget {
        protected String id; protected int width, height;
        UiWidget(String id, int w, int h) { this.id = id; this.width = w; this.height = h; }
        public abstract String renderHtml();
    }
    static class ButtonWidget extends UiWidget {
        final String label;
        ButtonWidget(String id, int w, int h, String label) { super(id, w, h); this.label = label; }
        public String renderHtml() { return "<button id='" + id + "'>" + label + "</button>"; }
    }
    static class TextInputWidget extends UiWidget {
        final String placeholder;
        TextInputWidget(String id, int w, int h, String ph) { super(id, w, h); this.placeholder = ph; }
        public String renderHtml() { return "<input id='" + id + "' placeholder='" + placeholder + "'/>"; }
    }
    static class ProgressBarWidget extends UiWidget {
        final int progressPercent;
        ProgressBarWidget(String id, int w, int h, int p) { super(id, w, h); this.progressPercent = Math.max(0, Math.min(100, p)); }
        public String renderHtml() { return "<progress id='" + id + "' value='" + progressPercent + "' max='100'></progress>"; }
    }

    // Завдання 8
    static abstract class IndustrialAsset {
        private final String name;
        protected final double initialCost;
        protected final int usefulLifeYears;
        IndustrialAsset(String name, double cost, int years) { this.name = name; this.initialCost = cost; this.usefulLifeYears = years; }
        public abstract double getBookValueAfterYears(int years);
    }
    static class LinearDepreciationAsset extends IndustrialAsset {
        LinearDepreciationAsset(String n, double c, int y) { super(n, c, y); }
        public double getBookValueAfterYears(int years) { return Math.max(0, initialCost * (1.0 - (double) years / usefulLifeYears)); }
    }
    static class DecliningBalanceAsset extends IndustrialAsset {
        final double rate;
        DecliningBalanceAsset(String n, double c, int y, double rate) { super(n, c, y); this.rate = rate; }
        public double getBookValueAfterYears(int years) { return initialCost * Math.pow(1.0 - rate, years); }
    }

    // Блок 2 (Завдання 9-16)
    private static void runBlock2() {
        System.out.println("=== Блок 2 (Завдання 9-16) ===");

        // Завдання 9
        Measurable[] ms = {new BankVault(50), new HighwayRoute(200), new CpuCore(3.8)};
        System.out.printf("Завдання 9: %.2f%n", computeAverage(ms));

        // Завдання 10
        EnergyConvertible[] ec = {new KineticBody(100, 10), new BatteryCell(2000)};
        System.out.printf("Завдання 10: %.2f Дж (%.4f кВт·год) | %.2f Дж (%.4f кВт·год)%n",
                ec[0].getEnergyJoules(), ec[0].getEnergyKwh(), ec[1].getEnergyJoules(), ec[1].getEnergyKwh());

        // Завдання 11
        AmphibiousRescueDrone d = new AmphibiousRescueDrone("50.45,30.52");
        testFlight(d); testDiving(d); logPosition(d);

        // Завдання 12
        DataValidator ev = new EmailValidator(), pv = new PositiveNumberValidator();
        System.out.println("Завдання 12: " + ev.validateOrDefault("x", "no@mail.com") + " | " + pv.validateOrDefault("5", "0") + " | " + DataValidator.isNotNullOrBlank("a"));

        // Завдання 13
        System.out.println("Завдання 13: " + new EmergencyBeacon().emitAlert());

        // Завдання 14
        EscrowSmartContract sc = new EscrowSmartContract("KEY");
        System.out.println("Завдання 14: " + sc.verifySignature("KEY") + " " + sc.executeContract(100) + " " + sc.getAuditTrail());

        // Завдання 15
        Transformable2D[] tr = {new BoundingBox(0, 0, 2, 3), new CircleRegion(1, 1, 2)};
        applyGlobalTransform(tr, 1, 1, 2);
        System.out.println("Завдання 15: " + tr[0].getClass().getSimpleName() + " & " + tr[1].getClass().getSimpleName());

        // Завдання 16
        DataExportable[] exp = {new StudentGradeRecord("Іван", 101, 90.0), new WeatherObservation("Київ", 15.0, 60)};
        System.out.println("Завдання 16: " + exp[0].toJson() + " | " + exp[1].toCsvRow());
    }

    // Завдання 9
    interface Measurable { double getMeasure(); }
    static class BankVault implements Measurable { final double kg; BankVault(double kg) { this.kg = kg; } public double getMeasure() { return kg; } }
    static class HighwayRoute implements Measurable { final double km; HighwayRoute(double km) { this.km = km; } public double getMeasure() { return km; } }
    static class CpuCore implements Measurable { final double ghz; CpuCore(double ghz) { this.ghz = ghz; } public double getMeasure() { return ghz; } }
    public static double computeAverage(Measurable[] items) {
        double s = 0;
        for (Measurable m : items) s += m.getMeasure();
        return s / items.length;
    }

    // Завдання 10
    interface EnergyConvertible {
        double SPEED_OF_LIGHT = 299_792_458.0;
        double JOULES_PER_KWH = 3_600_000.0;
        double getEnergyJoules();
        default double getEnergyKwh() { return getEnergyJoules() / JOULES_PER_KWH; }
    }
    static class KineticBody implements EnergyConvertible {
        final double m, v;
        KineticBody(double m, double v) { this.m = m; this.v = v; }
        public double getEnergyJoules() { return 0.5 * m * v * v; }
    }
    static class BatteryCell implements EnergyConvertible {
        final double wh;
        BatteryCell(double wh) { this.wh = wh; }
        public double getEnergyJoules() { return wh * 3600.0; }
    }

    // Завдання 11
    interface Flyable { void takeOff(); double getMaxAltitude(); }
    interface Swimmable { void dive(double depthMeters); double getMaxDepth(); }
    interface GpsTrackable { String getCoordinates(); }
    static class AmphibiousRescueDrone implements Flyable, Swimmable, GpsTrackable {
        final String coords;
        AmphibiousRescueDrone(String coords) { this.coords = coords; }
        public void takeOff() {}
        public double getMaxAltitude() { return 1000; }
        public void dive(double depthMeters) {}
        public double getMaxDepth() { return 100; }
        public String getCoordinates() { return coords; }
    }
    static void testFlight(Flyable f) { f.takeOff(); System.out.println("Завдання 11 Flyable: " + f.getMaxAltitude()); }
    static void testDiving(Swimmable s) { s.dive(10); System.out.println("Завдання 11 Swimmable: " + s.getMaxDepth()); }
    static void logPosition(GpsTrackable g) { System.out.println("Завдання 11 GPS: " + g.getCoordinates()); }

    // Завдання 12
    interface DataValidator {
        boolean isValid(String input);
        default String validateOrDefault(String input, String fallback) { return isValid(input) ? input : fallback; }
        static boolean isNotNullOrBlank(String s) { return s != null && !s.isBlank(); }
    }
    static class EmailValidator implements DataValidator {
        public boolean isValid(String input) { return DataValidator.isNotNullOrBlank(input) && input.contains("@") && input.contains("."); }
    }
    static class PositiveNumberValidator implements DataValidator {
        public boolean isValid(String input) {
            try { return Double.parseDouble(input) > 0; } catch (Exception e) { return false; }
        }
    }

    // Завдання 13
    interface AcousticSignal { default String emitAlert() { return "Sound alert"; } }
    interface OpticalSignal { default String emitAlert() { return "Light alert"; } }
    static class EmergencyBeacon implements AcousticSignal, OpticalSignal {
        @Override public String emitAlert() { return AcousticSignal.super.emitAlert() + " + " + OpticalSignal.super.emitAlert(); }
    }

    // Завдання 14
    interface Authenticatable { boolean verifySignature(String key); }
    interface Auditable { String getAuditTrail(); }
    interface BlockchainSmartContract extends Authenticatable, Auditable { boolean executeContract(double gasLimit); }
    static class EscrowSmartContract implements BlockchainSmartContract {
        final String key; String log = "init";
        EscrowSmartContract(String key) { this.key = key; }
        public boolean verifySignature(String key) { log += "->verify"; return this.key.equals(key); }
        public boolean executeContract(double gasLimit) { log += "->exec(" + gasLimit + ")"; return gasLimit > 0; }
        public String getAuditTrail() { return log; }
    }

    // Завдання 15
    interface Transformable2D { void translate(double dx, double dy); void scale(double factor); }
    static class BoundingBox implements Transformable2D {
        double x, y, w, h;
        BoundingBox(double x, double y, double w, double h) { this.x = x; this.y = y; this.w = w; this.h = h; }
        public void translate(double dx, double dy) { x += dx; y += dy; }
        public void scale(double factor) { w *= factor; h *= factor; }
    }
    static class CircleRegion implements Transformable2D {
        double x, y, r;
        CircleRegion(double x, double y, double r) { this.x = x; this.y = y; this.r = r; }
        public void translate(double dx, double dy) { x += dx; y += dy; }
        public void scale(double factor) { r *= factor; }
    }
    static void applyGlobalTransform(Transformable2D[] objects, double dx, double dy, double scaleFactor) {
        for (Transformable2D o : objects) { o.translate(dx, dy); o.scale(scaleFactor); }
    }

    // Завдання 16
    interface DataExportable { String toJson(); String toCsvRow(); }
    static class StudentGradeRecord implements DataExportable {
        final String name; final int group; final double gpa;
        StudentGradeRecord(String name, int group, double gpa) { this.name = name; this.group = group; this.gpa = gpa; }
        public String toJson() { return "{\"name\":\"" + name + "\",\"group\":" + group + ",\"gpa\":" + gpa + "}"; }
        public String toCsvRow() { return name + "," + group + "," + gpa; }
    }
    static class WeatherObservation implements DataExportable {
        final String city; final double tempC; final int humidity;
        WeatherObservation(String city, double tempC, int humidity) { this.city = city; this.tempC = tempC; this.humidity = humidity; }
        public String toJson() { return "{\"city\":\"" + city + "\",\"tempC\":" + tempC + ",\"humidity\":" + humidity + "}"; }
        public String toCsvRow() { return city + "," + tempC + "," + humidity; }
    }

    // Блок 3 (Завдання 17-24)
    private static void runBlock3() {
        System.out.println("=== Блок 3 (Завдання 17-24) ===");

        // Завдання 17
        Falcon f = new Falcon("Сокіл", 1.0, 250);
        EmperorPenguin p = new EmperorPenguin("Пінгвін", 25.0, 400);
        CargoPlane cp = new CargoPlane(800);
        System.out.println("Завдання 17: " + f.makeSound() + " " + p.makeSound() + " " + cp.getFlightSpeedKmh());

        // Завдання 18
        AbstractSmartAppliance[] apps = {new SmartLedChandelier("Hall", "L1", true, 50, 100), new SmartUnderfloorHeating("Bath", "H1", true, 500, 22)};
        System.out.println("Завдання 18: " + (apps[0].getCurrentWatts() + apps[1].getCurrentWatts()));

        // Завдання 19
        AbstractFinancialInstrument[] fin = {new TechGrowthStock("TSLA", 2, 1000), new BlueChipStock("AAPL", 5, 2000, 50), new FixedTermDeposit("DEP", 1, 10000, 0.1)};
        System.out.println("Завдання 19: " + (fin[0].getMarketValueUah() + fin[1].getMarketValueUah() + fin[2].getMarketValueUah()));

        // Завдання 20
        Rotation2DOperator rot = new Rotation2DOperator(Math.PI / 2);
        ProjectionXOperator prj = new ProjectionXOperator();
        Vec2D v = new Vec2D(3, 4);
        System.out.println("Завдання 20: " + rot.transform(v) + " -> " + rot.inverseTransform(rot.transform(v)) + " | " + prj.transform(v));

        // Завдання 21
        ElectricCityBus bus = new ElectricCityBus("AA0001AA", 1000, 40, 300);
        DieselDumpTruck trk = new DieselDumpTruck("AA0002AA", 5000, 20);
        CargoPassengerVan van = new CargoPassengerVan("AA0003AA", 2000, 1.2, 8);
        System.out.println("Завдання 21: " + bus.getSeatCount() + " " + trk.getMaxPayloadTons() + " " + van.getSeatCount());

        // Завдання 22
        HeavySniper snp = new HeavySniper("Sniper", 100, 3, 500, 90);
        CombatMedic med = new CombatMedic("Medic", 100, 5, 30);
        PaladinCaptain pal = new PaladinCaptain("Paladin", 150, 4, 20, 40, 20);
        System.out.println("Завдання 22: " + snp.fireShot() + " " + med.healAlly() + " " + pal.fireShot());

        // Завдання 23
        ElectronicScale sc = new ElectronicScale("SC-1"); sc.calibrate(10); sc.performMeasurement();
        GlassThermometer th = new GlassThermometer("TH-1"); th.performMeasurement();
        System.out.println("Завдання 23: " + sc.runSelfCheck());

        // Завдання 24
        CaesarCipherProcessor cc = new CaesarCipherProcessor(1);
        WhitespaceTrimmerProcessor wt = new WhitespaceTrimmerProcessor();
        String s = cc.process(wt.process("  a   b  "));
        System.out.println("Завдання 24: " + s + " -> " + cc.reverseProcess(s));
    }

    // Завдання 17
    static abstract class AbstractBird {
        protected final String species; protected double weightKg;
        AbstractBird(String sp, double w) { this.species = sp; this.weightKg = w; }
        public abstract String makeSound();
    }
    interface FlyableUnit { double getFlightSpeedKmh(); }
    interface SwimmingUnit { double getDiveDepthMeters(); }
    static class Falcon extends AbstractBird implements FlyableUnit {
        final double spd; Falcon(String sp, double w, double spd) { super(sp, w); this.spd = spd; }
        public String makeSound() { return "Cry"; }
        public double getFlightSpeedKmh() { return spd; }
    }
    static class EmperorPenguin extends AbstractBird implements SwimmingUnit {
        final double dep; EmperorPenguin(String sp, double w, double dep) { super(sp, w); this.dep = dep; }
        public String makeSound() { return "Squawk"; }
        public double getDiveDepthMeters() { return dep; }
    }
    static class CargoPlane implements FlyableUnit {
        final double spd; CargoPlane(double spd) { this.spd = spd; }
        public double getFlightSpeedKmh() { return spd; }
    }

    // Завдання 18
    static abstract class AbstractSmartAppliance {
        private final String room, model; protected boolean poweredOn;
        AbstractSmartAppliance(String r, String m, boolean p) { room = r; model = m; poweredOn = p; }
        public abstract double getCurrentWatts();
    }
    interface Dimmable { void setBrightness(int percent); }
    interface HeatingCapable { void setTargetTemperature(double celsius); }
    static class SmartLedChandelier extends AbstractSmartAppliance implements Dimmable {
        final double w; int b;
        SmartLedChandelier(String r, String m, boolean p, double w, int b) { super(r, m, p); this.w = w; this.b = b; }
        public void setBrightness(int percent) { b = percent; }
        public double getCurrentWatts() { return poweredOn ? w * b / 100.0 : 0; }
    }
    static class SmartUnderfloorHeating extends AbstractSmartAppliance implements HeatingCapable {
        final double w; double t;
        SmartUnderfloorHeating(String r, String m, boolean p, double w, double t) { super(r, m, p); this.w = w; this.t = t; }
        public void setTargetTemperature(double celsius) { t = celsius; }
        public double getCurrentWatts() { return poweredOn ? w : 0; }
    }

    // Завдання 19
    static abstract class AbstractFinancialInstrument {
        private final String ticker; protected int quantity;
        AbstractFinancialInstrument(String t, int q) { ticker = t; quantity = q; }
        public abstract double getMarketValueUah();
    }
    interface Tradable { boolean buy(int qty); boolean sell(int qty); }
    interface DividendPaying { double calculateAnnualDividend(); }
    static class TechGrowthStock extends AbstractFinancialInstrument implements Tradable {
        final double price;
        TechGrowthStock(String t, int q, double price) { super(t, q); this.price = price; }
        public double getMarketValueUah() { return quantity * price; }
        public boolean buy(int qty) { quantity += qty; return true; }
        public boolean sell(int qty) { if (qty > quantity) return false; quantity -= qty; return true; }
    }
    static class BlueChipStock extends AbstractFinancialInstrument implements Tradable, DividendPaying {
        final double price, div;
        BlueChipStock(String t, int q, double price, double div) { super(t, q); this.price = price; this.div = div; }
        public double getMarketValueUah() { return quantity * price; }
        public boolean buy(int qty) { quantity += qty; return true; }
        public boolean sell(int qty) { if (qty > quantity) return false; quantity -= qty; return true; }
        public double calculateAnnualDividend() { return quantity * div; }
    }
    static class FixedTermDeposit extends AbstractFinancialInstrument implements DividendPaying {
        final double sum, rate;
        FixedTermDeposit(String t, int q, double sum, double rate) { super(t, q); this.sum = sum; this.rate = rate; }
        public double getMarketValueUah() { return sum * quantity; }
        public double calculateAnnualDividend() { return getMarketValueUah() * rate; }
    }

    // Завдання 20
    static class Vec2D {
        final double x, y; Vec2D(double x, double y) { this.x = x; this.y = y; }
        public String toString() { return "(" + x + "," + y + ")"; }
    }
    static abstract class AbstractVectorOperator {
        private final String name; AbstractVectorOperator(String name) { this.name = name; }
        public abstract Vec2D transform(Vec2D v);
    }
    interface InvertibleOperator { Vec2D inverseTransform(Vec2D v); }
    static class Rotation2DOperator extends AbstractVectorOperator implements InvertibleOperator {
        final double a; Rotation2DOperator(double a) { super("Rot"); this.a = a; }
        public Vec2D transform(Vec2D v) { return new Vec2D(v.x * Math.cos(a) - v.y * Math.sin(a), v.x * Math.sin(a) + v.y * Math.cos(a)); }
        public Vec2D inverseTransform(Vec2D v) { return new Vec2D(v.x * Math.cos(-a) - v.y * Math.sin(-a), v.x * Math.sin(-a) + v.y * Math.cos(-a)); }
    }
    static class ProjectionXOperator extends AbstractVectorOperator {
        ProjectionXOperator() { super("ProjX"); }
        public Vec2D transform(Vec2D v) { return new Vec2D(v.x, 0); }
    }

    // Завдання 21
    static abstract class AbstractVehicle {
        protected final String plateNumber; protected double mileageKm;
        AbstractVehicle(String p, double m) { plateNumber = p; mileageKm = m; }
    }
    interface CargoCarrier { double getMaxPayloadTons(); }
    interface PassengerCarrier { int getSeatCount(); }
    interface ElectricPowered { double getBatteryCapacityKwh(); }
    static class ElectricCityBus extends AbstractVehicle implements PassengerCarrier, ElectricPowered {
        final int s; final double b;
        ElectricCityBus(String p, double m, int s, double b) { super(p, m); this.s = s; this.b = b; }
        public int getSeatCount() { return s; } public double getBatteryCapacityKwh() { return b; }
    }
    static class DieselDumpTruck extends AbstractVehicle implements CargoCarrier {
        final double t; DieselDumpTruck(String p, double m, double t) { super(p, m); this.t = t; }
        public double getMaxPayloadTons() { return t; }
    }
    static class CargoPassengerVan extends AbstractVehicle implements CargoCarrier, PassengerCarrier {
        final double t; final int s;
        CargoPassengerVan(String p, double m, double t, int s) { super(p, m); this.t = t; this.s = s; }
        public double getMaxPayloadTons() { return t; } public int getSeatCount() { return s; }
    }

    // Завдання 22
    static abstract class AbstractMilitaryUnit {
        protected final String unitName; protected int hp;
        AbstractMilitaryUnit(String n, int hp) { unitName = n; this.hp = hp; }
        public abstract int getMoveSpeed();
    }
    interface RangedAttacker { int getAttackRange(); int fireShot(); }
    interface FieldHealer { int healAlly(); }
    static class HeavySniper extends AbstractMilitaryUnit implements RangedAttacker {
        final int sp, r, d; HeavySniper(String n, int hp, int sp, int r, int d) { super(n, hp); this.sp = sp; this.r = r; this.d = d; }
        public int getMoveSpeed() { return sp; } public int getAttackRange() { return r; } public int fireShot() { return d; }
    }
    static class CombatMedic extends AbstractMilitaryUnit implements FieldHealer {
        final int sp, h; CombatMedic(String n, int hp, int sp, int h) { super(n, hp); this.sp = sp; this.h = h; }
        public int getMoveSpeed() { return sp; } public int healAlly() { return h; }
    }
    static class PaladinCaptain extends AbstractMilitaryUnit implements RangedAttacker, FieldHealer {
        final int sp, r, d, h; PaladinCaptain(String n, int hp, int sp, int r, int d, int h) { super(n, hp); this.sp = sp; this.r = r; this.d = d; this.h = h; }
        public int getMoveSpeed() { return sp; } public int getAttackRange() { return r; } public int fireShot() { return d; } public int healAlly() { return h; }
    }

    // Завдання 23
    static abstract class AbstractLabDevice {
        protected final String inventoryCode; AbstractLabDevice(String code) { inventoryCode = code; }
        public abstract void performMeasurement();
    }
    interface Calibratable { void calibrate(double referenceValue); }
    interface SelfDiagnostic { boolean runSelfCheck(); }
    static class ElectronicScale extends AbstractLabDevice implements Calibratable, SelfDiagnostic {
        ElectronicScale(String c) { super(c); }
        public void calibrate(double referenceValue) {}
        public boolean runSelfCheck() { return true; }
        public void performMeasurement() { System.out.println("Завдання 23 scale: " + inventoryCode); }
    }
    static class GlassThermometer extends AbstractLabDevice {
        GlassThermometer(String c) { super(c); }
        public void performMeasurement() { System.out.println("Завдання 23 thermo: " + inventoryCode); }
    }

    // Завдання 24
    interface TextProcessor { String process(String text); }
    interface ReversibleProcessor extends TextProcessor { String reverseProcess(String text); }
    static class CaesarCipherProcessor implements ReversibleProcessor {
        final int k; CaesarCipherProcessor(int k) { this.k = k; }
        public String process(String text) {
            StringBuilder sb = new StringBuilder();
            for (char c : text.toCharArray()) sb.append((char) (c + k));
            return sb.toString();
        }
        public String reverseProcess(String text) {
            StringBuilder sb = new StringBuilder();
            for (char c : text.toCharArray()) sb.append((char) (c - k));
            return sb.toString();
        }
    }
    static class WhitespaceTrimmerProcessor implements TextProcessor {
        public String process(String text) { return text.trim().replaceAll("\\s+", " "); }
    }

    // Блок 4 (Завдання 25-32)
    private static void runBlock4() {
        System.out.println("=== Блок 4 (Завдання 25-32) ===");

        // Завдання 25
        Shape2D[] sArr = {new CircleShape(2), new RectangleShape(3, 3)};
        for (Shape2D s : sArr) {
            if (s instanceof CircleShape c) System.out.println("Завдання 25 circle d=" + c.getDiameter());
            else if (s instanceof RectangleShape r) System.out.println("Завдання 25 rect diag=" + r.getDiagonal() + " sq=" + r.isSquare());
        }
        System.out.println("Завдання 25 null: " + (null instanceof Shape2D));

        // Завдання 26
        System.out.println("Завдання 26: " + chargeAllPossible(new Object[]{new Laptop(), new WiredPrinter()}));

        // Завдання 27
        AbstractWorker[] st = {new FullTimeDeveloper("A", 1000, 200, 5000), new FopContractor("B", 800, 100), new InternStudent("C", 300)};
        double base = 0, bonus = 0; int ins = 0;
        for (AbstractWorker w : st) {
            base += w.baseSalary;
            if (w instanceof BonusEligible be) bonus += be.calculateQuarterBonus();
            if (w instanceof MedicalInsured) ins++;
        }
        System.out.println("Завдання 27: base=" + base + " bonus=" + bonus + " insured=" + ins);

        // Завдання 28
        ShipModule[] mods = {new ShieldGenerator("S", false), new WarpDrive("W", false), new LifeSupportModule("L", false, 99)};
        for (ShipModule m : mods) {
            if (m instanceof ShieldGenerator sg) sg.rechargeShields(50);
            else if (m instanceof WarpDrive wd) System.out.println("Завдання 28 warp=" + wd.checkAntimatterContainment());
            else if (m instanceof LifeSupportModule ls) System.out.println("Завдання 28 o2=" + ls.getOxygenPercent());
        }

        // Завдання 29
        MediaItem[] media = {new VideoFile("v.mp4", 100, 2160, 120), new AudioFile("a.flac", 50, 1400), new EBookFile("b.pdf", 10, 200)};
        double mb = 0;
        for (MediaItem item : media) {
            if (item instanceof VideoFile v && v.is4K()) mb += v.sizeMb;
            else if (item instanceof AudioFile a && a.isLossless()) mb += a.sizeMb;
        }
        System.out.println("Завдання 29: mb=" + mb);

        // Завдання 30
        AbstractCustomer[] custs = {new VipCustomer(), new StudentCustomer(), new RegularCustomer()};
        for (AbstractCustomer c : custs) System.out.println("Завдання 30: " + calcPrice(100, c));

        // Завдання 31
        Matrix2x2[] mats = {new RotationMatrix2x2(0), new SingularMatrix2x2(1, 2, 2, 4)};
        for (Matrix2x2 m : mats) if (m instanceof InvertibleMatrix im) System.out.println("Завдання 31 inv det=" + im.inverse().determinant());

        // Завдання 32
        CargoContainer[] cnts = {new CargoContainer(new HazardousCargo() { public int getHazardClass() { return 3; } }, null),
                new CargoContainer(null, new RefrigeratedCargo() { public double getRequiredTempC() { return -5; } })};
        for (CargoContainer c : cnts) {
            if (c.h != null) System.out.println("Завдання 32 haz=" + c.h.getHazardClass());
            if (c.r != null) System.out.println("Завдання 32 ref=" + c.r.getRequiredTempC());
        }
    }

    // Завдання 26
    interface Rechargeable { void chargeToFull(); }
    static class Laptop implements Rechargeable { public void chargeToFull() {} }
    static class WiredPrinter {}
    public static int chargeAllPossible(Object[] items) {
        int c = 0;
        for (Object o : items) if (o instanceof Rechargeable r) { r.chargeToFull(); c++; }
        return c;
    }

    // Завдання 27
    static abstract class AbstractWorker { final double baseSalary; AbstractWorker(double s) { baseSalary = s; } }
    interface BonusEligible { double calculateQuarterBonus(); }
    interface MedicalInsured { double getInsuranceCoverage(); }
    static class FullTimeDeveloper extends AbstractWorker implements BonusEligible, MedicalInsured {
        final double b, c; FullTimeDeveloper(String n, double s, double b, double c) { super(s); this.b = b; this.c = c; }
        public double calculateQuarterBonus() { return b; } public double getInsuranceCoverage() { return c; }
    }
    static class FopContractor extends AbstractWorker implements BonusEligible {
        final double b; FopContractor(String n, double s, double b) { super(s); this.b = b; }
        public double calculateQuarterBonus() { return b; }
    }
    static class InternStudent extends AbstractWorker { InternStudent(String n, double s) { super(s); } }

    // Завдання 28
    static abstract class ShipModule { final String name; final boolean damaged; ShipModule(String n, boolean d) { name = n; damaged = d; } }
    static class ShieldGenerator extends ShipModule {
        ShieldGenerator(String n, boolean d) { super(n, d); }
        void rechargeShields(int megajoules) { System.out.println("Завдання 28 shield +" + megajoules); }
    }
    static class WarpDrive extends ShipModule {
        WarpDrive(String n, boolean d) { super(n, d); }
        boolean checkAntimatterContainment() { return !damaged; }
    }
    static class LifeSupportModule extends ShipModule {
        final double o2; LifeSupportModule(String n, boolean d, double o2) { super(n, d); this.o2 = o2; }
        double getOxygenPercent() { return o2; }
    }

    // Завдання 29
    static abstract class MediaItem { final String title; final double sizeMb; MediaItem(String t, double s) { title = t; sizeMb = s; } }
    static class VideoFile extends MediaItem {
        final int h, dur; VideoFile(String t, double s, int h, int dur) { super(t, s); this.h = h; this.dur = dur; }
        boolean is4K() { return h >= 2160; }
    }
    static class AudioFile extends MediaItem {
        final int br; AudioFile(String t, double s, int br) { super(t, s); this.br = br; }
        boolean isLossless() { return br >= 1000; }
    }
    static class EBookFile extends MediaItem {
        final int pages; EBookFile(String t, double s, int pages) { super(t, s); this.pages = pages; }
    }

    // Завдання 30
    static abstract class AbstractCustomer { public abstract double getDiscountPercent(); }
    static class VipCustomer extends AbstractCustomer { public double getDiscountPercent() { return 20.0; } }
    static class StudentCustomer extends AbstractCustomer { public double getDiscountPercent() { return 10.0; } }
    static class RegularCustomer extends AbstractCustomer { public double getDiscountPercent() { return 0.0; } }
    static double calcPrice(double price, AbstractCustomer c) { return price * (1.0 - c.getDiscountPercent() / 100.0); }

    // Завдання 31
    static class Matrix2x2 {
        final double a11, a12, a21, a22;
        Matrix2x2(double a11, double a12, double a21, double a22) { this.a11 = a11; this.a12 = a12; this.a21 = a21; this.a22 = a22; }
        double determinant() { return a11 * a22 - a12 * a21; }
    }
    interface InvertibleMatrix { Matrix2x2 inverse(); }
    interface OrthogonalMatrix { boolean checkOrthogonality(); }
    static class RotationMatrix2x2 extends Matrix2x2 implements InvertibleMatrix, OrthogonalMatrix {
        RotationMatrix2x2(double a) { super(Math.cos(a), -Math.sin(a), Math.sin(a), Math.cos(a)); }
        public Matrix2x2 inverse() { double d = determinant(); return new Matrix2x2(a22 / d, -a12 / d, -a21 / d, a11 / d); }
        public boolean checkOrthogonality() { return true; }
    }
    static class SingularMatrix2x2 extends Matrix2x2 { SingularMatrix2x2(double a, double b, double c, double d) { super(a, b, c, d); } }

    // Завдання 32
    interface HazardousCargo { int getHazardClass(); }
    interface RefrigeratedCargo { double getRequiredTempC(); }
    static class CargoContainer {
        final HazardousCargo h; final RefrigeratedCargo r;
        CargoContainer(HazardousCargo h, RefrigeratedCargo r) { this.h = h; this.r = r; }
    }

    // Блок 5 (Завдання 33-40)
    private static void runBlock5() {
        System.out.println("=== Блок 5 (Завдання 33-40) ===");

        // Завдання 33
        FinalCalibrationTable fct = new FinalCalibrationTable("S1", new double[]{1.0, 2.0});
        System.out.println("Завдання 33: " + FinalCalibrationTable.GRAVITY_G + " " + fct.getSensorSerial() + " " + Arrays.toString(fct.getCoeffs()));

        // Завдання 34
        AbstractSecurityProtocol sp = new JwtSecurityProtocol("tok");
        System.out.println("Завдання 34: " + sp.runSecureCommand("tok", "run") + " | " + sp.runSecureCommand("bad", "run"));

        // Завдання 35
        MetricSpaceElement m1 = new ImmutableVector3D(1, 2, 2), m2 = new ImmutableVector3D(4, 6, 2);
        System.out.println("Завдання 35: norm=" + m1.getNorm() + " dist=" + m1.distanceTo(m2));

        // Завдання 36
        PrintableDocument[] pd = {new FiscalReceipt("001", 1000.0), new WarehouseReport("OK")};
        System.out.println("Завдання 36: " + pd[0].formatForPrinter() + " | " + pd[1].formatForPrinter());

        // Завдання 37
        PowerProducer[] pp = {new NuclearStation("N1", 500), new SolarFarmStation("S1", 100), new HydroDamStation("H1", 200)};
        System.out.println("Завдання 37: " + new SmartGridController().totalNet(pp, 0.5));

        // Завдання 38
        CubicFunction cf = new CubicFunction();
        System.out.printf("Завдання 38: int=%.6f root=%.6f%n", cf.integrateTrapezoid(0, 3, 1000), cf.findRootBisection(2.0, 3.0, 1e-6));

        // Завдання 39
        AbstractCombatUnit u1 = new TrollWarlord("Troll", 100, 20, 1.5, 5), u2 = new RoyalPaladin("Paladin", 120, 10, 4);
        runRound(u1, u2);
    }

    // Завдання 33
    static final class FinalCalibrationTable {
        public static final double GRAVITY_G = 9.80665;
        private final String sensorSerial;
        private final double[] coefficients;
        FinalCalibrationTable(String s, double[] c) { sensorSerial = s; coefficients = Arrays.copyOf(c, c.length); }
        String getSensorSerial() { return sensorSerial; }
        double[] getCoeffs() { return Arrays.copyOf(coefficients, coefficients.length); }
    }

    // Завдання 34
    static abstract class AbstractSecurityProtocol {
        protected abstract boolean authenticateUser(String token);
        protected abstract String executePayload(String command);
        public final String runSecureCommand(String token, String command) {
            if (token == null || !authenticateUser(token)) return "403 FORBIDDEN";
            return "[AUDITED] " + executePayload(command);
        }
    }
    static class JwtSecurityProtocol extends AbstractSecurityProtocol {
        final String t; JwtSecurityProtocol(String t) { this.t = t; }
        protected boolean authenticateUser(String token) { return t.equals(token); }
        protected String executePayload(String command) { return "JWT:" + command; }
    }
    static class ApiKeySecurityProtocol extends AbstractSecurityProtocol {
        final String k; ApiKeySecurityProtocol(String k) { this.k = k; }
        protected boolean authenticateUser(String token) { return k.equals(token); }
        protected String executePayload(String command) { return "API:" + command; }
    }

    // Завдання 35
    interface MetricSpaceElement { double distanceTo(MetricSpaceElement other); double getNorm(); }
    public static final class ImmutableVector3D implements MetricSpaceElement {
        private final double x, y, z;
        public ImmutableVector3D(double x, double y, double z) { this.x = x; this.y = y; this.z = z; }
        public double getNorm() { return Math.sqrt(x * x + y * y + z * z); }
        public double distanceTo(MetricSpaceElement other) {
            ImmutableVector3D o = (ImmutableVector3D) other;
            return Math.sqrt((x - o.x) * (x - o.x) + (y - o.y) * (y - o.y) + (z - o.z) * (z - o.z));
        }
    }

    // Завдання 36
    interface PrintableDocument { String formatForPrinter(); }
    public static final class FiscalReceipt implements PrintableDocument {
        private final String fiscalNumber; private final double totalAmount, vatAmount;
        public FiscalReceipt(String num, double total) { fiscalNumber = num; totalAmount = total; vatAmount = total * 0.2; }
        public String formatForPrinter() { return "Receipt#" + fiscalNumber + " total=" + totalAmount + " vat=" + vatAmount; }
    }
    static class WarehouseReport implements PrintableDocument {
        final String info; WarehouseReport(String info) { this.info = info; }
        public String formatForPrinter() { return "Report: " + info; }
    }

    // Завдання 37
    interface PowerProducer { double produceMw(); }
    interface WeatherDependent { void updateWeatherCondition(double factor); }
    static abstract class AbstractPowerStation implements PowerProducer {
        protected final String stationId; AbstractPowerStation(String id) { stationId = id; }
        public final double getNetOutputMw() { return produceMw() * 0.95; }
    }
    static class NuclearStation extends AbstractPowerStation {
        final double mw; NuclearStation(String id, double mw) { super(id); this.mw = mw; }
        public double produceMw() { return mw; }
    }
    static class SolarFarmStation extends AbstractPowerStation implements WeatherDependent {
        final double mw; double f = 1.0; SolarFarmStation(String id, double mw) { super(id); this.mw = mw; }
        public void updateWeatherCondition(double factor) { f = factor; }
        public double produceMw() { return mw * f; }
    }
    static class HydroDamStation extends AbstractPowerStation implements WeatherDependent {
        final double mw; double f = 1.0; HydroDamStation(String id, double mw) { super(id); this.mw = mw; }
        public void updateWeatherCondition(double factor) { f = factor; }
        public double produceMw() { return mw * f; }
    }
    static class SmartGridController {
        double totalNet(PowerProducer[] arr, double f) {
            double s = 0;
            for (PowerProducer p : arr) {
                if (p instanceof WeatherDependent wd) wd.updateWeatherCondition(f);
                if (p instanceof AbstractPowerStation aps) s += aps.getNetOutputMw();
            }
            return s;
        }
    }

    // Завдання 38
    interface Integrable1D {
        double evaluate(double x);
        default double integrateTrapezoid(double a, double b, int n) {
            double h = (b - a) / n, s = 0.5 * (evaluate(a) + evaluate(b));
            for (int i = 1; i < n; i++) s += evaluate(a + i * h);
            return s * h;
        }
    }
    interface RootFindable { double findRootBisection(double left, double right, double eps); }
    static abstract class AbstractAnalyticFunction implements Integrable1D {}
    static class CubicFunction extends AbstractAnalyticFunction implements RootFindable {
        public double evaluate(double x) { return x * x * x - 2 * x - 5; }
        public double findRootBisection(double left, double right, double eps) {
            while ((right - left) / 2.0 > eps) {
                double mid = (left + right) / 2.0;
                if (evaluate(left) * evaluate(mid) <= 0) right = mid; else left = mid;
            }
            return (left + right) / 2.0;
        }
    }

    // Завдання 39
    static abstract class AbstractCombatUnit {
        protected final String name; protected int hp;
        AbstractCombatUnit(String n, int hp) { name = n; this.hp = hp; }
        public final boolean isAlive() { return hp > 0; }
        public abstract int calculateDamage();
    }
    interface CriticalStriker { double getCritMultiplier(); }
    interface SelfRegenerating { int regenerateHp(); }
    interface ShieldBearer { int absorbDamage(int incoming); }
    static class BerserkerAssasin extends AbstractCombatUnit implements CriticalStriker {
        final int d; final double m; BerserkerAssasin(String n, int hp, int d, double m) { super(n, hp); this.d = d; this.m = m; }
        public int calculateDamage() { return d; } public double getCritMultiplier() { return m; }
    }
    static class TrollWarlord extends AbstractCombatUnit implements CriticalStriker, SelfRegenerating {
        final int d, r; final double m; TrollWarlord(String n, int hp, int d, double m, int r) { super(n, hp); this.d = d; this.m = m; this.r = r; }
        public int calculateDamage() { return d; } public double getCritMultiplier() { return m; }
        public int regenerateHp() { hp += r; return r; }
    }
    static class RoyalPaladin extends AbstractCombatUnit implements ShieldBearer, SelfRegenerating {
        final int d, sh; RoyalPaladin(String n, int hp, int d, int sh) { super(n, hp); this.d = d; this.sh = sh; }
        public int calculateDamage() { return d; }
        public int absorbDamage(int incoming) { return Math.max(0, incoming - sh); }
        public int regenerateHp() { hp += 3; return 3; }
    }
    static void runRound(AbstractCombatUnit a, AbstractCombatUnit d) {
        if (!a.isAlive() || !d.isAlive()) return;
        if (a instanceof SelfRegenerating sr) sr.regenerateHp();
        int dmg = a.calculateDamage();
        if (a instanceof CriticalStriker cs) dmg = (int) Math.round(dmg * cs.getCritMultiplier());
        if (d instanceof ShieldBearer sb) dmg = sb.absorbDamage(dmg);
        d.hp = Math.max(0, d.hp - dmg);
        System.out.println("Завдання 39: " + a.name + " -> " + d.name + " dmg=" + dmg + " hp=" + d.hp);
    }
}