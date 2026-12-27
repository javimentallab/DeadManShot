# Política de privacidad — DeadManShot

*Última actualización: 27 de diciembre de 2026*

*[English](PRIVACY.md) · [Español](PRIVACY.es.md) · [Deutsch](PRIVACY.de.md) · [Français](PRIVACY.fr.md) · [Italiano](PRIVACY.it.md) · [Nederlands](PRIVACY.nl.md) · [Polski](PRIVACY.pl.md) · [Português](PRIVACY.pt.md) · [Русский](PRIVACY.ru.md) · [Українська](PRIVACY.uk.md) · [简体中文](PRIVACY.zh-CN.md) · [日本語](PRIVACY.ja.md) · [한국어](PRIVACY.ko.md) · [ไทย](PRIVACY.th.md) · [हिन्दी](PRIVACY.hi.md) · [Català](PRIVACY.ca.md) · [Galego](PRIVACY.gl.md) · [Euskara](PRIVACY.eu.md)*

## 1. Responsable del tratamiento

La aplicación DeadManShot (en adelante, «la Aplicación») se publica en Google Play, Huawei AppGallery y ONE store (en adelante, conjuntamente, «las Tiendas») por Javier Comyn Pérez, con domicilio en calle Olivos, número 36, 28670 Villaviciosa de Odón, Madrid, España (en adelante, «el Titular»), con el nombre de desarrollador javimentallab. El Titular es el responsable del tratamiento de los datos personales a que se refieren los apartados 7 y 8, y el Usuario puede dirigirse a él en jotacomyn@gmail.com.

## 2. Tratamiento de datos personales en la Aplicación

Las funciones de la Aplicación no envían ningún dato al Titular ni a ningún servidor de este. La Aplicación no dispone de cuentas de usuario ni de herramientas de analítica propias. La publicidad que muestra y la compra que la elimina se describen en los apartados 7 y 8.

## 3. Datos que la Aplicación transmite y sus destinatarios

Aparte de la publicidad y la compra, la Aplicación se conecta únicamente a los servidores que configura el Usuario, y solo para llevar a cabo las acciones que este configura:

- **Servidor de correo del Usuario (SMTP):** para enviar el correo redactado por el Usuario, con sus adjuntos, a los destinatarios que este elija, cuando vence el plazo o cuando el Usuario envía una prueba. La conexión está siempre cifrada (TLS) y se comprueba el certificado del servidor.
- **Ordenador del Usuario:** mediante Wake on LAN y SSH, para ejecutar las acciones que el Usuario haya activado: su propio comando, la destrucción de una clave, la destrucción de una carpeta y el apagado del ordenador.

La Aplicación no elige estos servidores, cuyos operadores tratan los datos conforme a sus propias condiciones. Los destinatarios del correo reciben lo que el Usuario haya escrito y adjuntado. El Titular no accede a estos datos ni interviene en su tratamiento.

## 4. Frecuencia cardiaca

Si el Usuario activa la función *Pulso*, la Aplicación lee las últimas mediciones de frecuencia cardiaca de la exportación de la base de datos de la aplicación Gadgetbridge que el Usuario elija. Las mediciones se leen en el propio dispositivo, no se envían a ninguna parte y solo se conservan el último valor y su hora, para mostrárselos al Usuario. El Titular no accede a estos datos.

## 5. Datos almacenados en el dispositivo

La Aplicación almacena en el almacenamiento privado del dispositivo: los ajustes del plazo; el correo (destinatarios, asunto, texto y lista de archivos adjuntos); la cuenta de envío; el resultado del último envío, con su fecha, su tipo (prueba o correo de aviso), si se realizó con éxito y, en caso contrario, el motivo del error; los datos del ordenador (direcciones, rutas, comando y usuario SSH); la huella del servidor SSH; la última medición de frecuencia cardiaca, y si al Usuario le corresponde ver anuncios, su elección sobre la publicidad y los datos que los componentes de publicidad y de compra necesitan para funcionar. Las contraseñas del correo y de SSH se almacenan cifradas con una clave que no sale nunca del Android Keystore. Los archivos adjuntos no se copian: la Aplicación conserva únicamente el permiso para leerlos en su ubicación. La copia de seguridad de la Aplicación está desactivada y no se activará, por lo que ninguno de estos datos sale del dispositivo en las copias de seguridad de Android. La desinstalación de la Aplicación los elimina todos.

## 6. Permisos

La Aplicación solicita al Usuario el permiso de notificaciones, a partir de Android 13, para los recordatorios, las alarmas y los resultados, y el de alarmas exactas («Alarmas y recordatorios»), para que el plazo se cumpla a su hora. Los demás permisos que utiliza la Aplicación se conceden al instalarla y figuran en su ficha de cada una de las Tiendas.

## 7. Publicidad

La Aplicación es gratuita y se financia con publicidad. Muestra un anuncio a pantalla completa cuando el Usuario la abre desde su icono, salvo que haya realizado la compra «Quitar anuncios» o que tuviera instalada la Aplicación cuando esta era de pago. En esos dos casos, la Aplicación no solicita anuncios.

Los anuncios los sirve Google (AdMob) en la versión de Google Play y en la de ONE store, y Huawei (Petal Ads) en la versión de Huawei AppGallery. Para ello, el componente publicitario de cada una de estas empresas, integrado en la Aplicación, recoge del dispositivo y le envía los datos siguientes:

- **Google:** la dirección IP, a partir de la cual puede estimarse la ubicación aproximada; el identificador de publicidad de Android y otros identificadores de la aplicación o de la cuenta; las interacciones con la Aplicación y con el anuncio, e información de diagnóstico y rendimiento.
- **Huawei:** el identificador de publicidad del dispositivo (OAID o, si están instalados los servicios de Google, el de Google); la marca, el modelo, el sistema, el idioma y otras características del dispositivo; la dirección IP, a partir de la cual puede estimarse la ubicación aproximada, y otros datos de la red; las interacciones con el anuncio, y los nombres y las categorías de las aplicaciones utilizadas recientemente.

La Aplicación no facilita a estas empresas ningún contenido del Usuario: ni los correos, ni sus destinatarios o adjuntos, ni las contraseñas, ni los datos del ordenador, ni la frecuencia cardiaca. La Aplicación no muestra anuncios al confirmar ni en los avisos. El Titular no recibe los datos de cada Usuario, sino únicamente estadísticas e ingresos agregados.

Por exigencia del artículo 13 del Reglamento (UE) 2016/679 del Parlamento Europeo y del Consejo, de 27 de abril de 2016, General de Protección de Datos, se señala lo siguiente:

- **Finalidad:** mostrar anuncios, personalizados o no según la elección del Usuario, medir su resultado y prevenir el fraude.
- **Base legal:** el consentimiento del Usuario (artículo 6.1.a del Reglamento General de Protección de Datos y artículo 22.2 de la Ley 34/2002, de 11 de julio, de servicios de la sociedad de la información y de comercio electrónico), que la Aplicación solicita antes de mostrar el primer anuncio en los países en que la ley lo exige. Algunos proveedores de publicidad invocan además, para determinados usos, su propio interés legítimo (artículo 6.1.f del mismo Reglamento); en la solicitud de consentimiento de Google, esos usos figuran desactivados y solo se activan si el Usuario consiente o los activa en las opciones.
- **Retirada del consentimiento:** el Usuario puede cambiar su elección en cualquier momento con el botón «Privacidad de los anuncios» de la Aplicación, sin que ello afecte a la licitud del tratamiento anterior. También puede eliminar o restablecer el identificador de publicidad en los ajustes de su dispositivo.
- **Destinatarios:** Google Ireland Limited, para los usuarios del Espacio Económico Europeo y Suiza, y Aspiegel SE, sociedad del grupo Huawei, para los usuarios del Espacio Económico Europeo; en los demás países, la sociedad que corresponda de cada grupo. También los proveedores de publicidad que figuran en la solicitud de consentimiento, elegidos por Google en las versiones de Google Play y ONE store. Todos ellos tratan los datos como responsables, conforme a sus propias políticas: https://policies.google.com/technologies/partner-sites y https://consumer.huawei.com/en/privacy/privacy-policy/.
- **Plazo de conservación:** el que establezca cada una de estas empresas. Huawei declara un plazo de un año para los usuarios de fuera de la China continental. El Titular no conserva estos datos.
- **Transferencias internacionales:** Google puede tratar los datos fuera del Espacio Económico Europeo, con las garantías que describe en https://policies.google.com/privacy/frameworks. Huawei declara que conserva en Alemania los datos de los usuarios de España y de los demás países del Espacio Económico Europeo (https://developer.huawei.com/consumer/en/doc/monetize/policy4-0000001146675575), y describe en https://consumer.huawei.com/en/privacy/privacy-policy/ las garantías que aplica a las transferencias fuera de dicho Espacio.

La versión de la Aplicación que se distribuye en GitHub y F-Droid no contiene publicidad ni compras, ni los componentes de estas empresas.

## 8. Datos de la compra

La compra «Quitar anuncios», única y opcional, se realiza a través de una de las Tiendas, que gestiona el pago conforme a sus propias condiciones y a su política de privacidad. El Titular no recibe los datos de pago del Usuario. De cada pedido, la Tienda correspondiente facilita al Titular datos limitados, como el número de pedido, la fecha, el importe y el país del comprador. Cada vez que se abre, la Aplicación consulta a la Tienda si la compra consta en la cuenta del Usuario y guarda la respuesta en el dispositivo. Este apartado se aplica también a los pedidos realizados cuando la Aplicación era de pago.

Por exigencia del artículo 13 del Reglamento (UE) 2016/679 del Parlamento Europeo y del Consejo, de 27 de abril de 2016, General de Protección de Datos, se señala lo siguiente:

- **Finalidad:** gestionar los pedidos y los reembolsos y cumplir las obligaciones contables y tributarias del Titular.
- **Base legal:** la ejecución del contrato de compra (artículo 6.1.b del Reglamento General de Protección de Datos) y el cumplimiento de las obligaciones legales del Titular (artículo 6.1.c).
- **Plazo de conservación:** el que exija la legislación tributaria; con carácter general, cuatro años (artículo 66 de la Ley General Tributaria). Transcurrido dicho plazo, los datos se suprimen.
- **Destinatarios:** los datos no se ceden a terceros, salvo obligación legal.

## 9. Derechos del Usuario

El Usuario puede ejercer los derechos de acceso, rectificación, supresión, limitación del tratamiento, oposición y portabilidad, en los términos de los artículos 15 a 22 del Reglamento General de Protección de Datos, dirigiéndose al Titular en jotacomyn@gmail.com. Asimismo, puede presentar una reclamación ante la Agencia Española de Protección de Datos (www.aepd.es).

## 10. Contacto

Las consultas relativas a esta política podrán dirigirse al Titular en jotacomyn@gmail.com o mediante una incidencia en https://github.com/javimentallab/DeadManShot/issues.
