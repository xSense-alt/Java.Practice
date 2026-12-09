package semester1.practice1;

import java.util.Arrays;

public class Practice10 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №10 (Завдання 1-40) ===");
        runBlock1();
        runBlock2();
        runBlock3();
        runBlock4();
        runBlock5();
    }

    // ==================== БЛОК 1 (Завдання 1-8) ====================

    private static void runBlock1() {
        // Завдання 1
        PayableInstrument[] gateway = {
            new CardGateway("Клієнт 1"),
            new WalletGateway("Клієнт 2", 40.0),
            new TransferGateway("Клієнт 3")
        };
        double sumPay = 0.0;
        for (PayableInstrument item : gateway) {
            sumPay += item.pay(10000.0);
        }
        System.out.printf("Завдання 1: сума по 3 оплатах = %.2f грн%n", sumPay);

        // Завдання 2
        Figure2D[] figures = {
            new RoundFigure(4.0),
            new BoxFigure(5.0, 6.0),
            new RegularTriangleFigure(6.0)
        };
        Figure2D largest = widestArea(figures);
        System.out.printf("Завдання 2: найбільша площа у %s = %.2f%n",
                largest.getClass().getSimpleName(), largest.area());

        // Завдання 3
        NormCalculator norms = new NormCalculator();
        double v1 = norms.lengthOf(-7.0);
        double v2 = norms.lengthOf(3.0, 4.0);
        double v3 = norms.lengthOf(new double[]{2.0, 3.0, 6.0});
        MathAction[] actions = {new SumAction(), new ProdAction(), new DistAction()};
        System.out.printf("Завдання 3: норми=%.1f, %.1f, %.1f; дії(3,4): ", v1, v2, v3);
        for (MathAction act : actions) {
            System.out.print(act.getClass().getSimpleName() + "=" + act.eval(3.0, 4.0) + " ");
        }
        System.out.println();

        // Завдання 4
        AlertChannel[] channels = {
            new MailChannel("ops@site.ua"),
            new TextMessageChannel("+380501112233"),
            new ChatBotChannel("alerts_room")
        };
        System.out.println("Завдання 4:");
        sendMassAlert(channels, "Перевірка системи сповіщень — повідомлення для всіх каналів доставки.");

        // Завдання 5
        DeliveryRate[] rates = {new TruckRate(), new PlaneRate(), new TrainRate()};
        DeliveryRate best = rates[0];
        for (DeliveryRate r : rates) {
            if (r.cost(250.0, 600.0) < best.cost(250.0, 600.0)) {
                best = r;
            }
        }
        System.out.printf("Завдання 5: кращий тариф = %s (%.2f грн)%n",
                best.getClass().getSimpleName(), best.cost(250.0, 600.0));

        // Завдання 6
        RealFunction[] realFuncs = {
            new ParabolaFn(2.0, -3.0, 1.0),
            new LogFn(5.0),
            new ExpFn(1.5, 0.5)
        };
        System.out.print("Завдання 6 (x=2.0): ");
        for (RealFunction rf : realFuncs) {
            System.out.printf("%s[y=%.2f, dy=%.2f] ", rf.getClass().getSimpleName(), rf.valueAt(2.0), rf.slopeAt(2.0));
        }
        System.out.println();

        // Завдання 7
        PageElement[] elements = {
            new ActionButton("b1", 100, 36, "Натисни"),
            new InputField("i1", 180, 30, "Логін"),
            new MeterBar("m1", 200, 18, 50)
        };
        String markup = renderDocument(elements);
        System.out.println("Завдання 7: довжина HTML = " + markup.length());

        // Завдання 8
        EquipmentItem[] shopItems = {
            new StraightLineItem("Станок", 500000.0, 10),
            new AcceleratedItem("Маніпулятор", 800000.0, 8, 0.2)
        };
        double leftValue = 0.0;
        for (EquipmentItem eq : shopItems) {
            leftValue += eq.valueAfter(3);
        }
        System.out.printf("Завдання 8: залишок через 3 роки = %.2f грн%n", leftValue);
    }

    static abstract class PayableInstrument {
        private final String payer;
        protected PayableInstrument(String payer) { this.payer = payer; }
        public String getPayer() { return payer; }
        public abstract double fee(double amount);
        public double pay(double amount) { return amount + fee(amount); }
    }
    static class CardGateway extends PayableInstrument {
        CardGateway(String payer) { super(payer); }
        @Override public double fee(double amount) { return amount * 0.015 + 5.0; }
    }
    static class WalletGateway extends PayableInstrument {
        private final double networkFee;
        WalletGateway(String payer, double networkFee) { super(payer); this.networkFee = networkFee; }
        @Override public double fee(double amount) { return networkFee; }
    }
    static class TransferGateway extends PayableInstrument {
        TransferGateway(String payer) { super(payer); }
        @Override public double fee(double amount) { return amount <= 50000.0 ? 0.0 : amount * 0.005; }
    }

    static abstract class Figure2D {
        public abstract double area();
        public abstract double perimeter();
    }
    static class RoundFigure extends Figure2D {
        private final double radius;
        RoundFigure(double radius) { this.radius = radius; }
        public double diameter() { return 2.0 * radius; }
        @Override public double area() { return Math.PI * radius * radius; }
        @Override public double perimeter() { return 2.0 * Math.PI * radius; }
    }
    static class BoxFigure extends Figure2D {
        private final double width, height;
        BoxFigure(double width, double height) { this.width = width; this.height = height; }
        public double diagonal() { return Math.hypot(width, height); }
        public boolean squareCheck() { return Math.abs(width - height) < 1e-9; }
        @Override public double area() { return width * height; }
        @Override public double perimeter() { return 2.0 * (width + height); }
    }
    static class RegularTriangleFigure extends Figure2D {
        private final double side;
        RegularTriangleFigure(double side) { this.side = side; }
        @Override public double area() { return (Math.sqrt(3.0) / 4.0) * side * side; }
        @Override public double perimeter() { return 3.0 * side; }
    }
    static Figure2D widestArea(Figure2D[] arr) {
        Figure2D top = arr[0];
        for (Figure2D f : arr) {
            if (f != null && f.area() > top.area()) top = f;
        }
        return top;
    }

    static class NormCalculator {
        double lengthOf(double x) { return Math.abs(x); }
        double lengthOf(double x, double y) { return Math.hypot(x, y); }
        double lengthOf(double[] coords) {
            double s = 0.0;
            for (double c : coords) s += c * c;
            return Math.sqrt(s);
        }
    }
    static abstract class MathAction {
        public abstract double eval(double a, double b);
    }
    static class SumAction extends MathAction {
        @Override public double eval(double a, double b) { return a + b; }
    }
    static class ProdAction extends MathAction {
        @Override public double eval(double a, double b) { return a * b; }
    }
    static class DistAction extends MathAction {
        @Override public double eval(double a, double b) { return Math.hypot(a, b); }
    }

    static abstract class AlertChannel {
        private final String target;
        protected AlertChannel(String target) { this.target = target; }
        protected String target() { return target; }
        public abstract String push(String text);
    }
    static class MailChannel extends AlertChannel {
        MailChannel(String target) { super(target); }
        @Override public String push(String text) { return "[Пошта -> " + target() + "] Тема: Тривога | " + text; }
    }
    static class TextMessageChannel extends AlertChannel {
        TextMessageChannel(String target) { super(target); }
        @Override public String push(String text) {
            String cut = text.length() > 70 ? text.substring(0, 67) + "..." : text;
            return "[SMS -> " + target() + "] " + cut;
        }
    }
    static class ChatBotChannel extends AlertChannel {
        ChatBotChannel(String target) { super(target); }
        @Override public String push(String text) { return "[Бот -> " + target() + "] **ALERT**: " + text; }
    }
    static void sendMassAlert(AlertChannel[] list, String text) {
        for (AlertChannel ch : list) {
            System.out.println("  " + ch.push(text));
        }
    }

    static abstract class DeliveryRate {
        public abstract double cost(double kg, double km);
    }
    static class TruckRate extends DeliveryRate {
        @Override public double cost(double kg, double km) { return 15.0 * km + 2.5 * kg; }
    }
    static class PlaneRate extends DeliveryRate {
        @Override public double cost(double kg, double km) { return 45.0 * km + 18.0 * kg + 500.0; }
    }
    static class TrainRate extends DeliveryRate {
        @Override public double cost(double kg, double km) { return 1200.0 + 4.0 * km + 0.8 * kg; }
    }

    static abstract class RealFunction {
        public abstract double valueAt(double x);
        public double slopeAt(double x) {
            double step = 1e-5;
            return (valueAt(x + step) - valueAt(x - step)) / (2.0 * step);
        }
    }
    static class ParabolaFn extends RealFunction {
        private final double a, b, c;
        ParabolaFn(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
        @Override public double valueAt(double x) { return a * x * x + b * x + c; }
    }
    static class LogFn extends RealFunction {
        private final double factor;
        LogFn(double factor) { this.factor = factor; }
        @Override public double valueAt(double x) { return x > 0.0 ? factor * Math.log(x) : Double.NaN; }
    }
    static class ExpFn extends RealFunction {
        private final double amp, rate;
        ExpFn(double amp, double rate) { this.amp = amp; this.rate = rate; }
        @Override public double valueAt(double x) { return amp * Math.exp(rate * x); }
    }

    static abstract class PageElement {
        protected final String elemId;
        protected final int w, h;
        protected PageElement(String elemId, int w, int h) { this.elemId = elemId; this.w = w; this.h = h; }
        public abstract String toHtml();
    }
    static class ActionButton extends PageElement {
        private final String caption;
        ActionButton(String id, int w, int h, String caption) { super(id, w, h); this.caption = caption; }
        @Override public String toHtml() { return "<button id='" + elemId + "'>" + caption + "</button>"; }
    }
    static class InputField extends PageElement {
        private final String hint;
        InputField(String id, int w, int h, String hint) { super(id, w, h); this.hint = hint; }
        @Override public String toHtml() { return "<input id='" + elemId + "' placeholder='" + hint + "'/>"; }
    }
    static class MeterBar extends PageElement {
        private final int percent;
        MeterBar(String id, int w, int h, int percent) {
            super(id, w, h);
            this.percent = Math.max(0, Math.min(100, percent));
        }
        @Override public String toHtml() { return "<progress id='" + elemId + "' value='" + percent + "' max='100'></progress>"; }
    }
    static String renderDocument(PageElement[] nodes) {
        StringBuilder out = new StringBuilder("<html><body>");
        for (PageElement n : nodes) out.append(n.toHtml());
        out.append("</body></html>");
        return out.toString();
    }

    static abstract class EquipmentItem {
        private final String title;
        protected final double startPrice;
        protected final int lifeYears;
        protected EquipmentItem(String title, double startPrice, int lifeYears) {
            this.title = title; this.startPrice = startPrice; this.lifeYears = lifeYears;
        }
        public String title() { return title; }
        public abstract double valueAfter(int years);
    }
    static class StraightLineItem extends EquipmentItem {
        StraightLineItem(String title, double startPrice, int lifeYears) { super(title, startPrice, lifeYears); }
        @Override public double valueAfter(int years) {
            return startPrice * Math.max(0.0, 1.0 - (double) years / lifeYears);
        }
    }
    static class AcceleratedItem extends EquipmentItem {
        private final double coeff;
        AcceleratedItem(String title, double startPrice, int lifeYears, double coeff) {
            super(title, startPrice, lifeYears); this.coeff = coeff;
        }
        @Override public double valueAfter(int years) { return startPrice * Math.pow(1.0 - coeff, years); }
    }

    // ==================== БЛОК 2 (Завдання 9-16) ====================

    private static void runBlock2() {
        // Завдання 9
        ValuedEntity[] valued = {new GoldVault(120.5), new RouteSegment(480.0), new ProcessorCore(4.8)};
        System.out.printf("Завдання 9: середнє = %.2f%n", averageValue(valued));

        // Завдання 10
        PowerSource[] sources = {new MovingMass(1000.0, 20.0), new AccumulatorPack(5000.0)};
        System.out.printf("Завдання 10: %.4f та %.4f кВт*год%n", sources[0].toKwh(), sources[1].toKwh());

        // Завдання 11
        HybridDrone rescue = new HybridDrone("50.45, 30.52");
        flyCheck(rescue);
        swimCheck(rescue);
        gpsCheck(rescue);

        // Завдання 12
        InputRule mailRule = new MailRule();
        InputRule numRule = new PositiveNumRule();
        System.out.printf("Завдання 12: %s | %s | %b%n",
                mailRule.checkOrElse("wrong", "stub@ua.com"),
                numRule.checkOrElse("15", "0"),
                InputRule.hasText("abc"));

        // Завдання 13
        DualBeacon siren = new DualBeacon();
        System.out.println("Завдання 13: " + siren.signal());

        // Завдання 14
        DealContract deal = new DealContract("SIG-77");
        boolean ran = deal.checkKey("SIG-77") && deal.run(12000.0);
        System.out.println("Завдання 14: виконано=" + ran + " (" + deal.history() + ")");

        // Завдання 15
        MovableShape[] scene = {new RectZone(0, 0, 10, 5), new DiscZone(2, 2, 4)};
        shiftAndScaleAll(scene, 4.0, 1.0, 2.0);
        System.out.println("Завдання 15: оброблено фігур = " + scene.length);

        // Завдання 16
        ExportableRow[] rows = {
            new GradeEntry("Учень", 101, 91.0),
            new ClimateEntry("Місто", 10.5, 68)
        };
        for (ExportableRow row : rows) {
            System.out.println("Завдання 16: JSON=" + row.asJson() + " | CSV=" + row.asCsv());
        }
    }

    interface ValuedEntity { double measure(); }
    static class GoldVault implements ValuedEntity {
        private final double kg;
        GoldVault(double kg) { this.kg = kg; }
        @Override public double measure() { return kg; }
    }
    static class RouteSegment implements ValuedEntity {
        private final double km;
        RouteSegment(double km) { this.km = km; }
        @Override public double measure() { return km; }
    }
    static class ProcessorCore implements ValuedEntity {
        private final double ghz;
        ProcessorCore(double ghz) { this.ghz = ghz; }
        @Override public double measure() { return ghz; }
    }
    static double averageValue(ValuedEntity[] list) {
        if (list == null || list.length == 0) return 0.0;
        double sum = 0.0;
        for (ValuedEntity v : list) sum += v.measure();
        return sum / list.length;
    }

    interface PowerSource {
        double LIGHT_SPEED = 299_792_458.0;
        double KWH_JOULES = 3_600_000.0;
        double energyJoules();
        default double toKwh() { return energyJoules() / KWH_JOULES; }
    }
    static class MovingMass implements PowerSource {
        private final double m, v;
        MovingMass(double m, double v) { this.m = m; this.v = v; }
        @Override public double energyJoules() { return 0.5 * m * v * v; }
    }
    static class AccumulatorPack implements PowerSource {
        private final double wh;
        AccumulatorPack(double wh) { this.wh = wh; }
        @Override public double energyJoules() { return wh * 3600.0; }
    }

    interface AirCapable { void liftOff(); double topAltitude(); }
    interface WaterCapable { void submerge(double meters); double topDepth(); }
    interface GeoTracked { String pos(); }
    static class HybridDrone implements AirCapable, WaterCapable, GeoTracked {
        private final String coordinates;
        HybridDrone(String coordinates) { this.coordinates = coordinates; }
        @Override public void liftOff() {}
        @Override public double topAltitude() { return 1200.0; }
        @Override public void submerge(double meters) {}
        @Override public double topDepth() { return 40.0; }
        @Override public String pos() { return coordinates; }
    }
    private static void flyCheck(AirCapable a) { a.liftOff(); }
    private static void swimCheck(WaterCapable w) { w.submerge(5.0); }
    private static void gpsCheck(GeoTracked g) { System.out.println("Завдання 11: gps=" + g.pos()); }

    interface InputRule {
        boolean valid(String raw);
        default String checkOrElse(String raw, String defVal) { return valid(raw) ? raw : defVal; }
        static boolean hasText(String s) { return s != null && !s.isBlank(); }
    }
    static class MailRule implements InputRule {
        @Override public boolean valid(String raw) {
            return InputRule.hasText(raw) && raw.indexOf('@') > 0 && raw.indexOf('.') > 0;
        }
    }
    static class PositiveNumRule implements InputRule {
        @Override public boolean valid(String raw) {
            if (!InputRule.hasText(raw)) return false;
            try { return Double.parseDouble(raw) > 0.0; } catch (NumberFormatException ex) { return false; }
        }
    }

    interface SoundAlarm { default String signal() { return "Звук тривоги"; } }
    interface LightAlarm { default String signal() { return "Світло тривоги"; } }
    static class DualBeacon implements SoundAlarm, LightAlarm {
        @Override public String signal() { return SoundAlarm.super.signal() + " + " + LightAlarm.super.signal(); }
    }

    interface SignCheckable { boolean checkKey(String key); }
    interface LoggableTrail { String history(); }
    interface ContractOps extends SignCheckable, LoggableTrail { boolean run(double gas); }
    static class DealContract implements ContractOps {
        private final String key;
        private String trace = "START";
        DealContract(String key) { this.key = key; }
        @Override public boolean checkKey(String k) {
            boolean ok = key.equals(k);
            trace += "->KEY:" + ok;
            return ok;
        }
        @Override public boolean run(double gas) {
            if (gas < 5000.0) return false;
            trace += "->RUN:" + gas;
            return true;
        }
        @Override public String history() { return trace; }
    }

    interface MovableShape {
        void move(double dx, double dy);
        void zoom(double factor);
    }
    static class RectZone implements MovableShape {
        private double x, y, w, h;
        RectZone(double x, double y, double w, double h) { this.x = x; this.y = y; this.w = w; this.h = h; }
        @Override public void move(double dx, double dy) { x += dx; y += dy; }
        @Override public void zoom(double factor) { w *= factor; h *= factor; }
    }
    static class DiscZone implements MovableShape {
        private double x, y, r;
        DiscZone(double x, double y, double r) { this.x = x; this.y = y; this.r = r; }
        @Override public void move(double dx, double dy) { x += dx; y += dy; }
        @Override public void zoom(double factor) { r *= factor; }
    }
    static void shiftAndScaleAll(MovableShape[] shapes, double dx, double dy, double factor) {
        for (MovableShape s : shapes) {
            s.move(dx, dy);
            s.zoom(factor);
        }
    }

    interface ExportableRow {
        String asJson();
        String asCsv();
    }
    static class GradeEntry implements ExportableRow {
        private final String student;
        private final int grp;
        private final double mark;
        GradeEntry(String student, int grp, double mark) { this.student = student; this.grp = grp; this.mark = mark; }
        @Override public String asJson() { return "{\"student\":\"" + student + "\",\"grp\":" + grp + ",\"mark\":" + mark + "}"; }
        @Override public String asCsv() { return student + ";" + grp + ";" + mark; }
    }
    static class ClimateEntry implements ExportableRow {
        private final String place;
        private final double temp;
        private final int hum;
        ClimateEntry(String place, double temp, int hum) { this.place = place; this.temp = temp; this.hum = hum; }
        @Override public String asJson() { return "{\"place\":\"" + place + "\",\"temp\":" + temp + ",\"hum\":" + hum + "}"; }
        @Override public String asCsv() { return place + ";" + temp + ";" + hum; }
    }

    // ==================== БЛОК 3 (Завдання 17-24) ====================

    private static void runBlock3() {
        // Завдання 17
        BaseBird[] flock = {new HawkBird(1.3), new PenguinBird(28.0)};
        CanFly[] flying = {(CanFly) flock[0], new FreightJet(820.0)};
        System.out.printf("Завдання 17: птахів=%d, літаків/крилатих=%d, швидкість=%.0f%n",
                flock.length, flying.length, flying[1].airSpeed());

        // Завдання 18
        BaseDevice[] homeDevices = {new CeilingLight("Зал", "L1", 60.0), new FloorWarmth("Санвузол", "W1", 1000.0)};
        double watts = 0.0;
        for (BaseDevice d : homeDevices) watts += d.wattsNow();
        System.out.printf("Завдання 18: споживання = %.1f Вт%n", watts);

        // Завдання 19
        AssetBase[] holdings = {
            new GrowthEquity("G1", 10, 4000.0),
            new YieldEquity("Y1", 5, 12000.0, 100.0),
            new DepositAccount("D1", 80000.0, 0.12)
        };
        double sumHoldings = 0.0;
        for (AssetBase a : holdings) sumHoldings += a.currentWorth();
        System.out.printf("Завдання 19: вартість = %.2f грн%n", sumHoldings);

        // Завдання 20
        PointVec p = new PointVec(3.0, 4.0);
        TurnOperator turn90 = new TurnOperator(Math.PI / 2.0);
        PointVec pRot = turn90.applyTo(p);
        PointVec pBack = turn90.undoOn(pRot);
        System.out.printf("Завдання 20: (%.1f,%.1f) -> (%.1f,%.1f) -> (%.1f,%.1f)%n",
                p.x, p.y, pRot.x, pRot.y, pBack.x, pBack.y);

        // Завдання 21
        FleetVehicle[] park = {
            new CityElectroBus("X1", 40, 300.0),
            new QuarryTruck("X2", 20.0),
            new UtilityVan("X3", 1.2, 5)
        };
        System.out.println("Завдання 21: машин = " + park.length);

        // Завдання 22
        TroopBase[] troops = {new MarksmanUnit("S1", 110), new MedicUnit("M1", 130), new KnightUnit("K1", 220)};
        System.out.println("Завдання 22: бійців = " + troops.length);

        // Завдання 23
        LabInstrument[] labSet = {new BalanceScale("B1"), new MercuryGauge("G1")};
        for (LabInstrument inst : labSet) inst.measure();
        System.out.println("Завдання 23: приладів = " + labSet.length);

        // Завдання 24
        StringStep[] steps = {new SpaceCleaner(), new ShiftEncoder(2)};
        String txt = "  Test   String  ";
        for (StringStep st : steps) txt = st.transform(txt);
        System.out.println("Завдання 24: '" + txt + "'");
    }

    static abstract class BaseBird {
        protected final String kind;
        protected double massKg;
        protected BaseBird(String kind, double massKg) { this.kind = kind; this.massKg = massKg; }
        public abstract String voice();
    }
    interface CanFly { double airSpeed(); }
    interface CanSwim { double diveLimit(); }
    static class HawkBird extends BaseBird implements CanFly {
        HawkBird(double massKg) { super("Яструб", massKg); }
        @Override public String voice() { return "Крик"; }
        @Override public double airSpeed() { return 250.0; }
    }
    static class PenguinBird extends BaseBird implements CanSwim {
        PenguinBird(double massKg) { super("Пінгвін", massKg); }
        @Override public String voice() { return "Крик"; }
        @Override public double diveLimit() { return 450.0; }
    }
    static class FreightJet implements CanFly {
        private final double kmh;
        FreightJet(double kmh) { this.kmh = kmh; }
        @Override public double airSpeed() { return kmh; }
    }

    interface PowerToggle { void on(); void off(); boolean active(); }
    static abstract class BaseDevice implements PowerToggle {
        private final String zone, code;
        protected boolean enabled = true;
        protected BaseDevice(String zone, String code) { this.zone = zone; this.code = code; }
        @Override public void on() { enabled = true; }
        @Override public void off() { enabled = false; }
        @Override public boolean active() { return enabled; }
        public abstract double wattsNow();
    }
    interface BrightnessControl { void level(int pct); }
    interface HeatControl { void temp(double c); }
    static class CeilingLight extends BaseDevice implements BrightnessControl {
        private final double maxW;
        private int pct = 80;
        CeilingLight(String zone, String code, double maxW) { super(zone, code); this.maxW = maxW; }
        @Override public void level(int pct) { this.pct = pct; }
        @Override public double wattsNow() { return enabled ? maxW * pct / 100.0 : 0.0; }
    }
    static class FloorWarmth extends BaseDevice implements HeatControl {
        private final double w;
        private double target = 22.0;
        FloorWarmth(String zone, String code, double w) { super(zone, code); this.w = w; }
        @Override public void temp(double c) { this.target = c; }
        @Override public double wattsNow() { return enabled ? w : 0.0; }
    }

    static abstract class AssetBase {
        private final String symbol;
        protected int units;
        protected AssetBase(String symbol, int units) { this.symbol = symbol; this.units = units; }
        public abstract double currentWorth();
    }
    interface MarketTrade { boolean buyMore(int n); boolean sellPart(int n); }
    interface PayoutHolder { double yearlyPayout(); }
    static class GrowthEquity extends AssetBase implements MarketTrade {
        private final double unitPrice;
        GrowthEquity(String symbol, int units, double unitPrice) { super(symbol, units); this.unitPrice = unitPrice; }
        @Override public double currentWorth() { return units * unitPrice; }
        @Override public boolean buyMore(int n) { units += n; return true; }
        @Override public boolean sellPart(int n) { if (n > units) return false; units -= n; return true; }
    }
    static class YieldEquity extends AssetBase implements MarketTrade, PayoutHolder {
        private final double unitPrice, divRate;
        YieldEquity(String symbol, int units, double unitPrice, double divRate) {
            super(symbol, units); this.unitPrice = unitPrice; this.divRate = divRate;
        }
        @Override public double currentWorth() { return units * unitPrice; }
        @Override public boolean buyMore(int n) { units += n; return true; }
        @Override public boolean sellPart(int n) { if (n > units) return false; units -= n; return true; }
        @Override public double yearlyPayout() { return units * divRate; }
    }
    static class DepositAccount extends AssetBase implements PayoutHolder {
        private final double sum, apr;
        DepositAccount(String symbol, double sum, double apr) { super(symbol, 1); this.sum = sum; this.apr = apr; }
        @Override public double currentWorth() { return sum; }
        @Override public double yearlyPayout() { return sum * apr; }
    }

    static class PointVec {
        final double x, y;
        PointVec(double x, double y) { this.x = x; this.y = y; }
    }
    static abstract class VecTransformBase {
        private final String opName;
        protected VecTransformBase(String opName) { this.opName = opName; }
        public abstract PointVec applyTo(PointVec v);
    }
    interface ReversibleOp { PointVec undoOn(PointVec v); }
    static class TurnOperator extends VecTransformBase implements ReversibleOp {
        private final double angle;
        TurnOperator(double angle) { super("Turn"); this.angle = angle; }
        @Override public PointVec applyTo(PointVec v) {
            return new PointVec(v.x * Math.cos(angle) - v.y * Math.sin(angle),
                    v.x * Math.sin(angle) + v.y * Math.cos(angle));
        }
        @Override public PointVec undoOn(PointVec v) {
            double back = -angle;
            return new PointVec(v.x * Math.cos(back) - v.y * Math.sin(back),
                    v.x * Math.sin(back) + v.y * Math.cos(back));
        }
    }
    static class ProjectOxOperator extends VecTransformBase {
        ProjectOxOperator() { super("ProjectOx"); }
        @Override public PointVec applyTo(PointVec v) { return new PointVec(v.x, 0.0); }
    }

    static abstract class FleetVehicle {
        private final String plate;
        protected double kmDriven;
        protected FleetVehicle(String plate) { this.plate = plate; }
    }
    interface PayloadCapable { double maxTons(); }
    interface SeatsCapable { int seats(); }
    interface BatteryCapable { double batteryKwh(); }
    static class CityElectroBus extends FleetVehicle implements SeatsCapable, BatteryCapable {
        private final int s; private final double kwh;
        CityElectroBus(String plate, int s, double kwh) { super(plate); this.s = s; this.kwh = kwh; }
        @Override public int seats() { return s; }
        @Override public double batteryKwh() { return kwh; }
    }
    static class QuarryTruck extends FleetVehicle implements PayloadCapable {
        private final double tons;
        QuarryTruck(String plate, double tons) { super(plate); this.tons = tons; }
        @Override public double maxTons() { return tons; }
    }
    static class UtilityVan extends FleetVehicle implements PayloadCapable, SeatsCapable {
        private final double tons; private final int s;
        UtilityVan(String plate, double tons, int s) { super(plate); this.tons = tons; this.s = s; }
        @Override public double maxTons() { return tons; }
        @Override public int seats() { return s; }
    }

    static abstract class TroopBase {
        private final String tag;
        protected int health;
        protected TroopBase(String tag, int health) { this.tag = tag; this.health = health; }
        public abstract int speed();
    }
    interface Shooter { int range(); int shotPower(); }
    interface HealerRole { int healPower(); }
    static class MarksmanUnit extends TroopBase implements Shooter {
        MarksmanUnit(String tag, int health) { super(tag, health); }
        @Override public int speed() { return 4; }
        @Override public int range() { return 10; }
        @Override public int shotPower() { return 80; }
    }
    static class MedicUnit extends TroopBase implements HealerRole {
        MedicUnit(String tag, int health) { super(tag, health); }
        @Override public int speed() { return 6; }
        @Override public int healPower() { return 45; }
    }
    static class KnightUnit extends TroopBase implements Shooter, HealerRole {
        KnightUnit(String tag, int health) { super(tag, health); }
        @Override public int speed() { return 5; }
        @Override public int range() { return 3; }
        @Override public int shotPower() { return 40; }
        @Override public int healPower() { return 35; }
    }

    static abstract class LabInstrument {
        private final String invId;
        protected LabInstrument(String invId) { this.invId = invId; }
        public abstract void measure();
    }
    interface CalibrateRole { void setRef(double val); }
    interface SelfTestRole { boolean checkOk(); }
    static class BalanceScale extends LabInstrument implements CalibrateRole, SelfTestRole {
        BalanceScale(String invId) { super(invId); }
        @Override public void measure() {}
        @Override public void setRef(double val) {}
        @Override public boolean checkOk() { return true; }
    }
    static class MercuryGauge extends LabInstrument {
        MercuryGauge(String invId) { super(invId); }
        @Override public void measure() {}
    }

    interface StringStep { String transform(String s); }
    interface UndoStep extends StringStep { String undoTransform(String s); }
    static class SpaceCleaner implements StringStep {
        @Override public String transform(String s) { return s.trim().replaceAll("\\s+", " "); }
    }
    static class ShiftEncoder implements UndoStep {
        private final int k;
        ShiftEncoder(int k) { this.k = k; }
        @Override public String transform(String s) { return shift(s, k); }
        @Override public String undoTransform(String s) { return shift(s, -k); }
        private String shift(String s, int delta) {
            StringBuilder b = new StringBuilder();
            for (char ch : s.toCharArray()) b.append((char) (ch + delta));
            return b.toString();
        }
    }

    // ==================== БЛОК 4 (Завдання 25-32) ====================

    private static void runBlock4() {
        // Завдання 25
        Figure2D[] sampleFigs = {new RoundFigure(5.0), new BoxFigure(4.0, 4.0), null};
        for (Figure2D f : sampleFigs) {
            if (f instanceof RoundFigure rf) {
                System.out.printf("Завдання 25: діаметр кола = %.1f%n", rf.diameter());
            } else if (f instanceof BoxFigure bf) {
                System.out.printf("Завдання 25: діагональ = %.2f, квадрат = %b%n", bf.diagonal(), bf.squareCheck());
            }
        }
        Figure2D emptyRef = null;
        System.out.println("Завдання 25: null instanceof Figure2D = " + (emptyRef instanceof Figure2D));

        // Завдання 26
        Object[] storage = {new NotebookGear(), new MonitorGear(), new ScooterGear(), new WatchGear()};
        System.out.println("Завдання 26: заряджено = " + refillBatteries(storage));

        // Завдання 27
        StaffMember[] team = {
            new StaffDev("С1", 70000.0, 10000.0, 40000.0),
            new StaffContractor("С2", 85000.0),
            new StaffIntern("С3", 12000.0, 1500.0)
        };
        runAudit(team);

        // Завдання 28
        HullPart[] parts = {new ShieldPart("P1"), new DrivePart("P2"), new AirPart("P3")};
        inspectHull(parts);

        // Завдання 29
        StoredMedia[] files = {
            new ClipMedia("movie.mp4", 30000.0, 2160, 7200),
            new TrackMedia("song.flac", 350.0, 1411),
            new TextBookMedia("book.pdf", 8.0, 300)
        };
        double mediaMb = 0.0;
        for (StoredMedia sm : files) {
            if (sm instanceof ClipMedia cm && cm.ultraHd()) mediaMb += cm.mb;
            else if (sm instanceof TrackMedia tm && tm.hiRes()) mediaMb += tm.mb;
        }
        System.out.printf("Завдання 29: обсяг = %.1f МБ%n", mediaMb);

        // Завдання 30
        BuyerBase[] buyers = {new VipBuyer("A"), new StudBuyer("B"), new BaseBuyer("C")};
        double rawPrice = 1000.0;
        System.out.print("Завдання 30: ");
        for (BuyerBase b : buyers) {
            double paid = rawPrice * (1.0 - b.discountPct() / 100.0);
            System.out.print(b.title + "=" + paid + " ");
        }
        System.out.println();

        // Завдання 31
        SquareMat2[] mats = {new RotMat2(Math.PI / 4.0), new ZeroDetMat2()};
        int invFound = 0;
        for (SquareMat2 m : mats) {
            if (m instanceof InvertibleMat2 im && im.invert() != null) invFound++;
        }
        System.out.println("Завдання 31: оборотних = " + invFound);

        // Завдання 32
        CustomBox[] boxes = {new TechBox("B1"), new ChemBox("B2", 2), new ColdBox("B3", -15.0)};
        int customsSpecial = 0;
        for (CustomBox cb : boxes) {
            if (cb instanceof HazardTag || cb instanceof ColdTag) customsSpecial++;
        }
        System.out.println("Завдання 32: спецконтейнерів = " + customsSpecial);
    }

    interface BatteryChargeable { void fullCharge(); }
    static class NotebookGear implements BatteryChargeable { @Override public void fullCharge() {} }
    static class ScooterGear implements BatteryChargeable { @Override public void fullCharge() {} }
    static class WatchGear implements BatteryChargeable { @Override public void fullCharge() {} }
    static class MonitorGear {}
    static int refillBatteries(Object[] items) {
        int done = 0;
        for (Object o : items) {
            if (o instanceof BatteryChargeable bc) {
                bc.fullCharge();
                done++;
            }
        }
        return done;
    }

    static abstract class StaffMember {
        final String fullName;
        final double basePay;
        protected StaffMember(String fullName, double basePay) { this.fullName = fullName; this.basePay = basePay; }
    }
    interface BonusRole { double quarterBonus(); }
    interface InsuredRole { double coverSum(); }
    static class StaffDev extends StaffMember implements BonusRole, InsuredRole {
        private final double bonus, cover;
        StaffDev(String n, double s, double bonus, double cover) { super(n, s); this.bonus = bonus; this.cover = cover; }
        @Override public double quarterBonus() { return bonus; }
        @Override public double coverSum() { return cover; }
    }
    static class StaffContractor extends StaffMember {
        StaffContractor(String n, double s) { super(n, s); }
    }
    static class StaffIntern extends StaffMember implements BonusRole {
        private final double bonus;
        StaffIntern(String n, double s, double bonus) { super(n, s); this.bonus = bonus; }
        @Override public double quarterBonus() { return bonus; }
    }
    static void runAudit(StaffMember[] people) {
        double payTotal = 0.0, bonusTotal = 0.0;
        int insuredQty = 0;
        for (StaffMember p : people) {
            payTotal += p.basePay;
            if (p instanceof BonusRole br) bonusTotal += br.quarterBonus();
            if (p instanceof InsuredRole) insuredQty++;
        }
        System.out.printf("Завдання 27: фонд=%.0f, премії=%.0f, застраховані=%d%n", payTotal, bonusTotal, insuredQty);
    }

    static abstract class HullPart {
        final String partName;
        boolean broken;
        protected HullPart(String partName) { this.partName = partName; }
    }
    static class ShieldPart extends HullPart {
        ShieldPart(String name) { super(name); }
        void boostShield(int mj) {}
    }
    static class DrivePart extends HullPart {
        DrivePart(String name) { super(name); }
        boolean coreSafe() { return true; }
    }
    static class AirPart extends HullPart {
        AirPart(String name) { super(name); }
        double oxygenLevel() { return 21.0; }
    }
    static void inspectHull(HullPart[] parts) {
        for (HullPart hp : parts) {
            if (hp instanceof ShieldPart sp) sp.boostShield(300);
            else if (hp instanceof DrivePart dp) dp.coreSafe();
            else if (hp instanceof AirPart ap) ap.oxygenLevel();
        }
        System.out.println("Завдання 28: оглянуто модулів = " + parts.length);
    }

    static abstract class StoredMedia {
        final String fileName;
        final double mb;
        protected StoredMedia(String fileName, double mb) { this.fileName = fileName; this.mb = mb; }
    }
    static class ClipMedia extends StoredMedia {
        final int heightPx, sec;
        ClipMedia(String n, double mb, int heightPx, int sec) { super(n, mb); this.heightPx = heightPx; this.sec = sec; }
        boolean ultraHd() { return heightPx >= 2160; }
    }
    static class TrackMedia extends StoredMedia {
        final int kbps;
        TrackMedia(String n, double mb, int kbps) { super(n, mb); this.kbps = kbps; }
        boolean hiRes() { return kbps >= 1000; }
    }
    static class TextBookMedia extends StoredMedia {
        final int pages;
        TextBookMedia(String n, double mb, int pages) { super(n, mb); this.pages = pages; }
    }

    static abstract class BuyerBase {
        final String title;
        protected BuyerBase(String title) { this.title = title; }
        public abstract double discountPct();
    }
    static class VipBuyer extends BuyerBase {
        VipBuyer(String title) { super(title); }
        @Override public double discountPct() { return 20.0; }
    }
    static class StudBuyer extends BuyerBase {
        StudBuyer(String title) { super(title); }
        @Override public double discountPct() { return 10.0; }
    }
    static class BaseBuyer extends BuyerBase {
        BaseBuyer(String title) { super(title); }
        @Override public double discountPct() { return 0.0; }
    }

    static class SquareMat2 {
        final double m11, m12, m21, m22;
        SquareMat2(double m11, double m12, double m21, double m22) {
            this.m11 = m11; this.m12 = m12; this.m21 = m21; this.m22 = m22;
        }
        double det() { return m11 * m22 - m12 * m21; }
    }
    interface InvertibleMat2 { SquareMat2 invert(); }
    interface OrthogonalMat2 { boolean isOrtho(); }
    static class RotMat2 extends SquareMat2 implements InvertibleMat2, OrthogonalMat2 {
        RotMat2(double ang) { super(Math.cos(ang), -Math.sin(ang), Math.sin(ang), Math.cos(ang)); }
        @Override public SquareMat2 invert() { return new SquareMat2(m11, m21, m12, m22); }
        @Override public boolean isOrtho() { return Math.abs(det() - 1.0) < 1e-6; }
    }
    static class ZeroDetMat2 extends SquareMat2 {
        ZeroDetMat2() { super(1.0, 2.0, 2.0, 4.0); }
    }

    static abstract class CustomBox {
        final String code;
        protected CustomBox(String code) { this.code = code; }
    }
    interface HazardTag { int hazardLvl(); }
    interface ColdTag { double targetC(); }
    static class TechBox extends CustomBox { TechBox(String code) { super(code); } }
    static class ChemBox extends CustomBox implements HazardTag {
        private final int lvl;
        ChemBox(String code, int lvl) { super(code); this.lvl = lvl; }
        @Override public int hazardLvl() { return lvl; }
    }
    static class ColdBox extends CustomBox implements ColdTag {
        private final double c;
        ColdBox(String code, double c) { super(code); this.c = c; }
        @Override public double targetC() { return c; }
    }

    // ==================== БЛОК 5 (Завдання 33-40) ====================

    private static void runBlock5() {
        // Завдання 33
        double[] srcCoeffs = {1.0, 2.5, 4.0};
        CalibrationSheet sheet = new CalibrationSheet("CAL-01", srcCoeffs);
        srcCoeffs[0] = 555.0;
        System.out.printf("Завдання 33: coeff[0] = %.1f%n", sheet.coeffAt(0));

        // Завдання 34
        AuthGuard jwtGuard = new TokenGuard();
        AuthGuard keyGuard = new KeyGuard();
        System.out.println("Завдання 34: " + jwtGuard.runProtected("Bearer_ok", "SYNC")
                + " | " + keyGuard.runProtected("Key_ok", "CHECK"));

        // Завдання 35
        SpaceVector a = new ImmutablePoint3(1.0, 2.0, 2.0);
        SpaceVector b = new ImmutablePoint3(4.0, 6.0, 2.0);
        System.out.printf("Завдання 35: norm=%.1f, dist=%.1f%n", a.norm(), a.dist(b));

        // Завдання 36
        DocPrinter[] docs = {new TaxSlip("SLIP-01", 1200.0), new StockSheet("Склад")};
        System.out.println("Завдання 36: " + docs[0].printText());

        // Завдання 37
        EnergyNode[] net = {new ReactorNode("R1", 1000.0), new SunNode("S1", 200.0), new DamNode("H1", 350.0)};
        double totalMw = 0.0;
        for (EnergyNode en : net) {
            if (en instanceof WeatherFactor wf) wf.setWeather(0.8);
            totalMw += en.outputMw();
        }
        System.out.printf("Завдання 37: мережа = %.2f МВт%n", totalMw);

        // Завдання 38
        PolyThree poly = new PolyThree();
        double areaInt = poly.trapezoidArea(0.0, 3.0, 1000);
        double rootVal = poly.bisectRoot(2.0, 3.0, 1e-6);
        System.out.printf("Завдання 38: інтеграл=%.4f, корінь=%.6f%n", areaInt, rootVal);

        // Завдання 39
        FighterBase[] fighters = {
            new AssassinFighter("F1", 200),
            new WarlordFighter("F2", 320),
            new PaladinFighter("F3", 300)
        };
        fightTurn(fighters[0], fighters[2]);
        fightTurn(fighters[1], fighters[0]);

        // Завдання 40
        System.out.println("Завдання 40: код зібрано, можна робити git add / commit / push.");
    }

    static class CalibrationSheet {
        public static final double FREE_FALL = 9.80665;
        private final String serial;
        private final double[] coeffs;
        CalibrationSheet(String serial, double[] coeffs) {
            this.serial = serial;
            this.coeffs = Arrays.copyOf(coeffs, coeffs.length);
        }
        double coeffAt(int i) { return coeffs[i]; }
    }

    static abstract class AuthGuard {
        protected abstract boolean checkAuth(String secret);
        protected abstract String doWork(String cmd);
        public final String runProtected(String secret, String cmd) {
            if (secret == null || !checkAuth(secret)) return "403 FORBIDDEN";
            return "[AUDITED] " + doWork(cmd);
        }
    }
    static class TokenGuard extends AuthGuard {
        @Override protected boolean checkAuth(String secret) { return secret.startsWith("Bearer_"); }
        @Override protected String doWork(String cmd) { return "TOKEN:" + cmd; }
    }
    static class KeyGuard extends AuthGuard {
        @Override protected boolean checkAuth(String secret) { return secret.startsWith("Key_"); }
        @Override protected String doWork(String cmd) { return "KEY:" + cmd; }
    }

    interface SpaceVector {
        double dist(SpaceVector other);
        double norm();
    }
    public static final class ImmutablePoint3 implements SpaceVector {
        private final double x, y, z;
        public ImmutablePoint3(double x, double y, double z) { this.x = x; this.y = y; this.z = z; }
        @Override public double norm() { return Math.sqrt(x * x + y * y + z * z); }
        @Override public double dist(SpaceVector other) {
            if (other instanceof ImmutablePoint3 p) {
                return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2) + Math.pow(z - p.z, 2));
            }
            return Math.abs(this.norm() - other.norm());
        }
    }

    interface DocPrinter { String printText(); }
    public static final class TaxSlip implements DocPrinter {
        private final String num;
        private final double total;
        private final double vat;
        public TaxSlip(String num, double total) {
            this.num = num;
            this.total = total;
            this.vat = total - (total / 1.20);
        }
        @Override public String printText() {
            return String.format("Чек #%s: %.2f грн (ПДВ %.2f грн)", num, total, vat);
        }
    }
    static class StockSheet implements DocPrinter {
        private final String label;
        StockSheet(String label) { this.label = label; }
        @Override public String printText() { return "Звіт: " + label; }
    }

    interface EnergyNode { double outputMw(); }
    interface WeatherFactor { void setWeather(double k); }
    static abstract class StationBase implements EnergyNode {
        private final String id;
        protected StationBase(String id) { this.id = id; }
        protected abstract double grossMw();
        public final double netMw() { return grossMw() * 0.95; }
        @Override public double outputMw() { return netMw(); }
    }
    static class ReactorNode extends StationBase {
        private final double cap;
        ReactorNode(String id, double cap) { super(id); this.cap = cap; }
        @Override protected double grossMw() { return cap; }
    }
    static class SunNode extends StationBase implements WeatherFactor {
        private final double peak;
        private double k = 1.0;
        SunNode(String id, double peak) { super(id); this.peak = peak; }
        @Override public void setWeather(double k) { this.k = k; }
        @Override protected double grossMw() { return peak * k; }
    }
    static class DamNode extends StationBase implements WeatherFactor {
        private final double nom;
        private double k = 1.0;
        DamNode(String id, double nom) { super(id); this.nom = nom; }
        @Override public void setWeather(double k) { this.k = k; }
        @Override protected double grossMw() { return nom * k; }
    }

    interface IntegrableCurve {
        double at(double x);
        default double trapezoidArea(double a, double b, int steps) {
            double h = (b - a) / steps;
            double acc = 0.5 * (at(a) + at(b));
            for (int i = 1; i < steps; i++) acc += at(a + i * h);
            return acc * h;
        }
    }
    interface RootSolver { double bisectRoot(double left, double right, double eps); }
    static abstract class CurveBase implements IntegrableCurve {}
    static class PolyThree extends CurveBase implements RootSolver {
        @Override public double at(double x) { return x * x * x - 2.0 * x - 5.0; }
        @Override public double bisectRoot(double left, double right, double eps) {
            double lo = left, hi = right;
            while ((hi - lo) / 2.0 > eps) {
                double mid = (lo + hi) / 2.0;
                if (at(lo) * at(mid) <= 0.0) hi = mid;
                else lo = mid;
            }
            return (lo + hi) / 2.0;
        }
    }

    static abstract class FighterBase {
        private final String title;
        protected int hp;
        protected FighterBase(String title, int hp) { this.title = title; this.hp = hp; }
        public String title() { return title; }
        public final boolean alive() { return hp > 0; }
        public abstract int hitDamage();
    }
    interface CritRole { double critFactor(); }
    interface RegenRole { int healTick(); }
    interface BlockRole { int reduceHit(int dmg); }
    static class AssassinFighter extends FighterBase implements CritRole {
        AssassinFighter(String title, int hp) { super(title, hp); }
        @Override public int hitDamage() { return 60; }
        @Override public double critFactor() { return 2.0; }
    }
    static class WarlordFighter extends FighterBase implements CritRole, RegenRole {
        WarlordFighter(String title, int hp) { super(title, hp); }
        @Override public int hitDamage() { return 50; }
        @Override public double critFactor() { return 1.5; }
        @Override public int healTick() { hp += 20; return 20; }
    }
    static class PaladinFighter extends FighterBase implements BlockRole, RegenRole {
        PaladinFighter(String title, int hp) { super(title, hp); }
        @Override public int hitDamage() { return 45; }
        @Override public int reduceHit(int dmg) { return (int) (dmg * 0.7); }
        @Override public int healTick() { hp += 15; return 15; }
    }
    static void fightTurn(FighterBase attacker, FighterBase defender) {
        if (attacker instanceof RegenRole rr) rr.healTick();
        int dmg = attacker.hitDamage();
        if (attacker instanceof CritRole cr) dmg = (int) (dmg * cr.critFactor());
        if (defender instanceof BlockRole br) dmg = br.reduceHit(dmg);
        defender.hp = Math.max(0, defender.hp - dmg);
        System.out.printf("Завдання 39: %s -> %s: %d шкоди (HP=%d)%n",
                attacker.title(), defender.title(), dmg, defender.hp);
    }
}