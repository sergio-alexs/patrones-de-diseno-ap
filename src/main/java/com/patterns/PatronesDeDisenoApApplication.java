package com.patterns;

import com.patterns.behavioral.chainofresponsibility.Tarjeta;
import com.patterns.behavioral.command.CreditCard;
import com.patterns.behavioral.command.CreditCardActivateCommand;
import com.patterns.behavioral.command.CreditCardDesactivateCommand;
import com.patterns.behavioral.command.CreditCardInvoker;
import com.patterns.behavioral.interpreter.AndExpression;
import com.patterns.behavioral.interpreter.Expression;
import com.patterns.behavioral.interpreter.OrExpression;
import com.patterns.behavioral.interpreter.TerminalExpression;
import com.patterns.behavioral.iterator.CardList;
import com.patterns.behavioral.iterator.Iterator;
import com.patterns.behavioral.iterator.List;
import com.patterns.behavioral.mediator.ConcreteColleage1;
import com.patterns.behavioral.mediator.ConcreteColleage2;
import com.patterns.behavioral.mediator.ConcreteMediator;
import com.patterns.behavioral.memento.Article;
import com.patterns.behavioral.memento.ArticleMemento;
import com.patterns.behavioral.memento.Carataker;
import com.patterns.behavioral.observer.Coche;
import com.patterns.behavioral.observer.MessagePublisher;
import com.patterns.behavioral.observer.Peaton;
import com.patterns.behavioral.observer.Semaforo;
import com.patterns.behavioral.state.MobileAlertStateContext;
import com.patterns.behavioral.state.Silent;
import com.patterns.behavioral.state.Vibration;
import com.patterns.behavioral.strategy.CapitalStrategyTextFormatter;
import com.patterns.behavioral.strategy.Context;
import com.patterns.behavioral.strategy.LowerStrategyTestFormatter;
import com.patterns.behavioral.templatemethod.Paypal;
import com.patterns.behavioral.templatemethod.Visa;
import com.patterns.behavioral.visitor.*;
import com.patterns.creational.abstractfactory.AbstractFactory;
import com.patterns.creational.abstractfactory.Card;
import com.patterns.creational.abstractfactory.FactoryProvider;
import com.patterns.creational.abstractfactory.PaymentMethod;
import com.patterns.creational.factorymethod.Payment;
import com.patterns.creational.factorymethod.PaymentFactory;
import com.patterns.creational.factorymethod.TypePayment;
import com.patterns.creational.prototype.PrototypeCard;
import com.patterns.creational.prototype.PrototypeFactory;
import com.patterns.structural.bridge.ClassicCreditCard;
import com.patterns.structural.bridge.SecureCreditCard;
import com.patterns.structural.bridge.UnsecureCreditCard;
import com.patterns.structural.composite.CuentaAhorro;
import com.patterns.structural.composite.CuentaComponent;
import com.patterns.structural.composite.CuentaComposite;
import com.patterns.structural.composite.CuentaCorriente;
import com.patterns.structural.decorator.*;
import com.patterns.structural.facade.CreditMarket;
import com.patterns.structural.flyweight.Enemy;
import com.patterns.structural.flyweight.EnemyFactory;
import com.patterns.structural.proxy.Internet;
import com.patterns.structural.proxy.ProxyInternet;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Random;


/**
 * Clase principal de la aplicación Spring Boot.
 * Esta clase implementa CommandLineRunner para ejecutar código al iniciar la aplicación.
 * Se utiliza para probar y demostrar el uso de diferentes patrones de diseño.
 */
@SpringBootApplication
public class PatronesDeDisenoApApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(PatronesDeDisenoApApplication.class, args);
	}

	/**
	 * Este método se ejecuta al iniciar la aplicación.
	 * Descomenta las llamadas a los métodos 'probar...' para probar cada patrón de diseño.
	 * @param args Argumentos de la línea de comandos.
	 * @throws Exception
	 */
	@Override
	public void run(String... args) throws Exception {

		// --- PATRONES CREACIONALES ---
		//probarFactoryMethod();
		//probarAbstractFactory();
		//probarBuilder();
		//probarPrototype();
		//probarSinglenton();

		// --- PATRONES DE COMPORTAMIENTO ---
		//probarChainOfResponsability();
		//probarCommand();
		//probarIterator();
		//probarMediator();
		//probarMemento();
		//probarObserver();
		//probarState();
		//probarInterpreter();
		//probarStrategy();
		//probarTemplateMethod();
		//probarVisitor();

		// --- PATRONES ESTRUCTURALES ---
		//probarAdapter();
		//probarBridge();
		//probarComposite();
		//probarDecorator();
		//probarFacade();
		//probarFlyweight();
		probarProxy();

	}

	/**
	 * Prueba del patrón Factory Method.
	 * Factory Method: Define una interfaz para crear un objeto, pero deja que las subclases
	 * decidan qué clase instanciar.
	 */
	private static void probarFactoryMethod(){
		Payment payment = PaymentFactory.buildPayment(TypePayment.CARD);
		payment.doPayment();
	}

	/**
	 * Prueba del patrón Abstract Factory.
	 * Abstract Factory: Proporciona una interfaz para crear familias de objetos relacionados
	 * o dependientes sin especificar sus clases concretas.
	 */
	private static void probarAbstractFactory(){
		AbstractFactory abstractFactory = FactoryProvider.getFactory("Card");
		Card tarjeta = (Card) abstractFactory.create("VISA");

		AbstractFactory abstractFactory1 = FactoryProvider.getFactory("PaymentMethod");
		PaymentMethod paymentMethod = (PaymentMethod) abstractFactory1.create("DEBIT");

		System.out.println("Un tarjeta de tipo: " + tarjeta.getCardType() + " con el metodo de pago: " + paymentMethod.doPayment());
	}

	/**
	 * Prueba del patrón Builder.
	 * Builder: Separa la construcción de un objeto complejo de su representación para que el
	 * mismo proceso de construcción pueda crear diferentes representaciones.
	 */
	private static void probarBuilder(){
		com.patterns.creational.builder.Card card = new com.patterns.creational.builder.Card.CardBuilder("VISA",
				"0000 1111 2222 3333")
				.name("Alberto")
				.expires(2030)
				.credit(true)
				.build();

		System.out.println(card);

		com.patterns.creational.builder.Card card2 = new com.patterns.creational.builder.Card.CardBuilder("AMEX",
				"9999 9999 9999 9999")
				.build();

		System.out.println(card2);
	}

	/**
	 * Prueba del patrón Prototype.
	 * Prototype: Especifica los tipos de objetos a crear utilizando una instancia prototípica
	 * y crea nuevos objetos copiando este prototipo.
	 */
	private static void probarPrototype(){
		PrototypeFactory.loadCard();
		try {
			PrototypeCard visa = PrototypeFactory.getInstance(PrototypeFactory.CartType.VISA);
			visa.getCard();

			PrototypeCard amex = PrototypeFactory.getInstance(PrototypeFactory.CartType.AMEX);
			amex.getCard();

		}catch (CloneNotSupportedException e){
			e.printStackTrace();
		}
	}

	/**
	 * Prueba del patrón Singleton.
	 * Singleton: Asegura que una clase solo tenga una instancia y proporciona un punto de acceso global a ella.
	 */
	private static void probarSinglenton(){
		com.patterns.creational.singlenton.Card.getINSTANCE().setCardNumber("1234-1234-1234-1324");
		System.out.println(com.patterns.creational.singlenton.Card.getINSTANCE().getCardNumber());
	}

	/**
	 * Prueba del patrón Chain of Responsibility.
	 * Chain of Responsibility: Evita acoplar el remitente de una solicitud a su receptor
	 * al dar a más de un objeto la oportunidad de manejar la solicitud.
	 */
	private static void probarChainOfResponsability(){
		Tarjeta tarjeta = new Tarjeta();
		tarjeta.crediCardRequest(100000);
	}

	/**
	 * Prueba del patrón Command.
	 * Command: Encapsula una solicitud como un objeto, lo que le permite parametrizar
	 * clientes con diferentes solicitudes, poner en cola o registrar solicitudes y
	 * admitir operaciones que se pueden deshacer.
	 */
	private static void probarCommand(){
		CreditCard creditCard = new CreditCard();
		CreditCard creditCardDeactivate= new CreditCard();

		CreditCardInvoker invoker = new CreditCardInvoker();

		invoker.setCommand(new CreditCardActivateCommand(creditCard));
		invoker.run();
		System.out.println("--------------------");
		invoker.setCommand(new CreditCardDesactivateCommand(creditCardDeactivate));
		invoker.run();
	}

	/**
	 * Prueba del patrón Iterator.
	 * Iterator: Proporciona una forma de acceder a los elementos de un objeto agregado
	 * secuencialmente sin exponer su representación subyacente.
	 */
	private static void probarIterator(){
		com.patterns.behavioral.iterator.Card[] cards = new com.patterns.behavioral.iterator.Card[5];
		cards[0] = new com.patterns.behavioral.iterator.Card("VISA");
		cards[1] = new com.patterns.behavioral.iterator.Card("AMEX");
		cards[2] = new com.patterns.behavioral.iterator.Card("MASTER CARD");
		cards[3] = new com.patterns.behavioral.iterator.Card("GOOGLE CARD");
		cards[4] = new com.patterns.behavioral.iterator.Card("APPLE CARD");

		List lista = new CardList(cards);
		Iterator iterator = lista.iterator();

		while (iterator.hasNext()){
			com.patterns.behavioral.iterator.Card tarjeta = (com.patterns.behavioral.iterator.Card)iterator.next();
			System.out.println(tarjeta.getType());
		}

	}

	/**
	 * Prueba del patrón Mediator.
	 * Mediator: Define un objeto que encapsula cómo un conjunto de objetos interactúan.
	 */
	private static void probarMediator(){
		ConcreteMediator mediator = new ConcreteMediator();
		ConcreteColleage1 user1 = new ConcreteColleage1(mediator);
		ConcreteColleage2 user2 = new ConcreteColleage2(mediator);

		mediator.setUser1(user1);
		mediator.setUser2(user2);

		user1.send("Hola soy user1");
		user2.send("Hola user1, soy user2");
	}

	/**
	 * Prueba del patrón Memento.
	 * Memento: Sin violar la encapsulación, captura y externaliza el estado interno de un
	 * objeto para que el objeto pueda ser restaurado a este estado más tarde.
	 */
	private static void probarMemento(){
		Carataker carataker = new Carataker();
		Article article = new Article("Alberto", "Memento es una pelicula");
		article.setText(article.getText() + " de Nolan");
		System.out.println(article.getText());

		carataker.addMemento(article.createMemento());
		article.setText(article.getText() + " protagonizada por Guy Pearce");
		System.out.println(article.getText());

		carataker.addMemento(article.createMemento());

		article.setText(article.getText() + " y Leonardo DiCaprio");
		System.out.println(article.getText());

		ArticleMemento memento1 = carataker.getMemento(0);
		ArticleMemento memento2 = carataker.getMemento(1);

		article.restoreMemento(memento1);
		System.out.println(article.getText());


		article.restoreMemento(memento2);
		System.out.println(article.getText());

		article.setText(article.getText() + " del año ");

	}

	/**
	 * Prueba del patrón Observer.
	 * Observer: Define una dependencia de uno a muchos entre objetos para que cuando un objeto
	 * cambia de estado, todos sus dependientes sean notificados y actualizados automáticamente.
	 */
	private static void probarObserver(){
		Coche coche = new Coche();
		Peaton peaton = new Peaton();
		MessagePublisher messagePublisher = new MessagePublisher();

		messagePublisher.attach(coche);
		messagePublisher.attach(peaton);
		messagePublisher.notifyUpdate(new Semaforo("ROJO_COCHE"));
		try{
			Thread.sleep(2000);
		}catch (Exception e){

		}
		messagePublisher.notifyUpdate(new Semaforo("VERDE_COCHE"));
	}

	/**
	 * Prueba del patrón State.
	 * State: Permite que un objeto altere su comportamiento cuando su estado interno cambia.
	 */
	private static void probarState(){
		MobileAlertStateContext context = new MobileAlertStateContext();
		context.alert();
		context.alert();
		context.setState(new Vibration());
		context.alert();
		context.alert();
		context.setState(new Silent());
		context.alert();
		context.alert();
	}

	/**
	 * Prueba del patrón Interpreter.
	 * Interpreter: Dado un lenguaje, define una representación para su gramática junto con un
	 * intérprete que utiliza la representación para interpretar sentencias en el lenguaje.
	 */
	private static void probarInterpreter(){
		Expression cero = new TerminalExpression("0");
		Expression uno = new TerminalExpression("1");

		Expression containBoolean = new OrExpression(cero, uno);
		Expression containsOneAndCero = new AndExpression(cero, uno);

		System.out.println(containBoolean.interpret("cero"));
		System.out.println(containBoolean.interpret("0"));

		System.out.println(containsOneAndCero.interpret("0"));
		System.out.println(containsOneAndCero.interpret("0, 1"));
	}

	/**
	 * Prueba del patrón Strategy.
	 * Strategy: Define una familia de algoritmos, encapsula cada uno y los hace intercambiables.
	 */
	private static void probarStrategy(){
		Context context = new Context(new CapitalStrategyTextFormatter());
		context.publishText("Este texto será convertido a MAYUSCULAS a través del algoritmo");

		context = new Context(new LowerStrategyTestFormatter());
		context.publishText("Esto texto SERA CONVERTIDO a MINUSCULAS a través del algortimo");
	}

	/**
	 * Prueba del patrón Template Method.
	 * Template Method: Define el esqueleto de un algoritmo en una operación, delegando algunos pasos a las subclases.
	 */
	private static void probarTemplateMethod(){
		com.patterns.behavioral.templatemethod.Payment payment = new Visa();
		payment.makePayment();

		payment = new Paypal();
		payment.makePayment();
	}

	/**
	 * Prueba del patrón Visitor.
	 * Visitor: Representa una operación a realizar sobre los elementos de una estructura de objetos.
	 */
	private static void probarVisitor(){
		OfertaElement ofertaElement = new OfertaGasolina();
		ofertaElement.accept(new BlackCreditCardVisitor());

		ofertaElement = new OfertaVuelos();
		ofertaElement.accept(new ClassicCreditCardVisitor());
	}

	/**
	 * Prueba del patrón Adapter.
	 * Adapter: Convierte la interfaz de una clase en otra interfaz que los clientes esperan.
	 */
	private static void probarAdapter(){
		com.patterns.structural.adapter.CreditCard creditCard = new com.patterns.structural.adapter.CreditCard();
		creditCard.pay("classic");
		creditCard.pay("gold");
		creditCard.pay("black");
		creditCard.pay("silver");
	}

	/**
	 * Prueba del patrón Bridge.
	 * Bridge: Desacopla una abstracción de su implementación para que las dos puedan variar independientemente.
	 */
	private static void probarBridge(){
		com.patterns.structural.bridge.CreditCard classic = new ClassicCreditCard(new UnsecureCreditCard());
		classic.realizarPago();

		classic = new ClassicCreditCard(new SecureCreditCard());
		classic.realizarPago();
	}

	/**
	 * Prueba del patrón Composite.
	 * Composite: Compone objetos en estructuras de árbol para representar jerarquías de parte-to-do.
	 */
	private static void probarComposite(){
		CuentaComponent cuentaCorriente = new CuentaCorriente(1000.0, "Alberto");
		CuentaComponent cuentaAhorro = new CuentaAhorro(20000.0, "Alberto");

		CuentaComposite cuentaComposite = new CuentaComposite();
		cuentaComposite.addCuenta(cuentaCorriente);
		cuentaComposite.addCuenta(cuentaAhorro);

		cuentaComposite.showAccountName();
		cuentaComposite.getAmount();
	}

	/**
	 * Prueba del patrón Decorator.
	 * Decorator: Agrega responsabilidades adicionales a un objeto dinámicamente.
	 */
	private static void probarDecorator(){
		com.patterns.structural.decorator.Credit gold = new Gold();

		Credit blackInternationalPayment = new Black();
		blackInternationalPayment = new InternationalPaymentDecorator(blackInternationalPayment);

		Credit goldSecureInternational = new Gold();
		goldSecureInternational = new InternationalPaymentDecorator(goldSecureInternational);
		goldSecureInternational = new SecureDecorator(goldSecureInternational);

		System.out.println("----Tarjeta Gold con configuración----");
		gold.showCredit();

		System.out.println("----Tarjeta Black con configuración----");
		blackInternationalPayment.showCredit();

		System.out.println("----Tarjeta Gold2 con configuración----");
		goldSecureInternational.showCredit();

	}

	/**
	 * Prueba del patrón Facade.
	 * Facade: Proporciona una interfaz unificada para un conjunto de interfaces en un subsistema.
	 */
	private static void probarFacade(){
		CreditMarket creditMarket = new CreditMarket();
		creditMarket.showCreditBlack();
		creditMarket.showCreditGold();
		creditMarket.showCreditSilver();
	}

	/**
	 * Prueba del patrón Flyweight.
	 * Flyweight: Utiliza el uso compartido para admitir un gran número de objetos de grano fino de manera eficiente.
	 */
	private static void probarFlyweight(){
		for(int i=0; i<15; i++){
			Enemy enemy = EnemyFactory.getEnemy(getRandomEnemyType());
			enemy.setWeapon(getRandomWeapon());
			enemy.lifePoints();
		}
	}

	private static String getRandomWeapon(){
		Random r = new Random();
		int randInt = r.nextInt(weapon.length);
		return weapon[randInt];
	}

	private static String getRandomEnemyType(){
		Random r = new Random();
		int randInt = r.nextInt(enemyType.length);
		return enemyType[randInt];
	}

	private static String[] enemyType = {"Private", "Detective"};
	private static String[] weapon = {"Fusil", "Revolver", "Pistola", "Metralleta", "Lanza Granadas", "9mm"};

	/**
	 * Prueba del patrón Proxy.
	 * Proxy: Proporciona un sustituto o marcador de posición para otro objeto para controlar el acceso a él.
	 */
	private static void probarProxy(){
		Internet internet = new ProxyInternet();
		try {
			internet.connectTo("udemy.com");
			internet.connectTo("facebook.com");
		}catch (Exception e){
			System.out.println(e.getMessage());
		}
	}
}
