# Politique de confidentialité — DeadManShot

*Dernière mise à jour : 27 décembre 2026*

*[English](PRIVACY.md) · [Español](PRIVACY.es.md) · [Deutsch](PRIVACY.de.md) · [Français](PRIVACY.fr.md) · [Italiano](PRIVACY.it.md) · [Nederlands](PRIVACY.nl.md) · [Polski](PRIVACY.pl.md) · [Português](PRIVACY.pt.md) · [Русский](PRIVACY.ru.md) · [Українська](PRIVACY.uk.md) · [简体中文](PRIVACY.zh-CN.md) · [日本語](PRIVACY.ja.md) · [한국어](PRIVACY.ko.md) · [ไทย](PRIVACY.th.md) · [हिन्दी](PRIVACY.hi.md) · [Català](PRIVACY.ca.md) · [Galego](PRIVACY.gl.md) · [Euskara](PRIVACY.eu.md)*

## 1. Responsable du traitement

L'application DeadManShot (l'« Application ») est publiée sur Google Play, Huawei AppGallery et ONE store (collectivement, les « Boutiques ») par Javier Comyn Pérez, domicilié à calle Olivos, número 36, 28670 Villaviciosa de Odón, Madrid, España (le « Fournisseur »), sous le nom de développeur javimentallab. Le Fournisseur est le responsable du traitement des données à caractère personnel visées aux sections 7 et 8, et l'Utilisateur peut contacter le Fournisseur à l'adresse jotacomyn@gmail.com.

## 2. Traitement de données à caractère personnel dans l'Application

Les fonctions de l'Application n'envoient aucune donnée au Fournisseur ni à aucun serveur de celui-ci. L'Application ne comporte ni comptes d'utilisateur, ni outils d'analyse propres. La publicité qu'elle affiche et l'achat qui la supprime sont décrits aux sections 7 et 8.

## 3. Données transmises par l'Application et leurs destinataires

Hormis la publicité et l'achat, l'Application se connecte uniquement aux serveurs que configure l'Utilisateur, et seulement pour exécuter les actions que celui-ci configure :

- **Serveur de messagerie de l'Utilisateur (SMTP) :** pour envoyer le courrier électronique rédigé par l'Utilisateur, avec ses pièces jointes, aux destinataires que celui-ci choisit, lorsque l'échéance est atteinte ou lorsque l'Utilisateur envoie un test. La connexion est toujours chiffrée (TLS) et le certificat du serveur est vérifié.
- **Ordinateur de l'Utilisateur :** au moyen de Wake on LAN et de SSH, pour exécuter les actions que l'Utilisateur a activées : sa propre commande, la destruction d'une clé, la destruction d'un dossier et l'arrêt de l'ordinateur.

L'Application ne choisit pas ces serveurs, dont les opérateurs traitent les données conformément à leurs propres conditions. Les destinataires du courrier électronique reçoivent ce que l'Utilisateur a écrit et joint. Le Fournisseur n'accède pas à ces données et n'intervient pas dans leur traitement.

## 4. Fréquence cardiaque

Si l'Utilisateur active la fonction *Pouls*, l'Application lit les dernières mesures de fréquence cardiaque à partir de l'exportation de la base de données de l'application Gadgetbridge que l'Utilisateur choisit. Les mesures sont lues sur l'appareil lui-même, ne sont envoyées nulle part et seules la dernière valeur et son heure sont conservées, afin de les présenter à l'Utilisateur. Le Fournisseur n'accède pas à ces données.

## 5. Données stockées sur l'appareil

L'Application stocke dans l'espace de stockage privé de l'appareil : les réglages de l'échéance ; le courrier électronique (destinataires, objet, texte et liste des pièces jointes) ; le compte d'envoi ; le résultat du dernier envoi, avec sa date, son type (test ou courrier électronique d'alerte), s'il a réussi et, dans le cas contraire, le motif de l'erreur ; les données de l'ordinateur (adresses, chemins, commande et utilisateur SSH) ; l'empreinte du serveur SSH; la dernière mesure de fréquence cardiaque, ainsi que l'indication de l'affichage ou non de publicité à l'Utilisateur, son choix en matière de publicité et les données dont les composants de publicité et d'achat ont besoin pour fonctionner. Les mots de passe de la messagerie et de SSH sont stockés sous forme chiffrée au moyen d'une clé qui ne quitte jamais l'Android Keystore. Les pièces jointes ne sont pas copiées : l'Application conserve uniquement l'autorisation de les lire à leur emplacement. La sauvegarde de l'Application est désactivée et ne sera pas activée ; par conséquent, aucune de ces données ne quitte l'appareil dans les sauvegardes d'Android. La désinstallation de l'Application les supprime toutes.

## 6. Autorisations

L'Application demande à l'Utilisateur l'autorisation relative aux notifications, à partir d'Android 13, pour les rappels, les alarmes et les résultats, et celle relative aux alarmes exactes (« Alarmes et rappels »), afin que l'échéance soit respectée à l'heure. Les autres autorisations utilisées par l'Application sont accordées lors de son installation et figurent sur sa fiche dans chacune des Boutiques.

## 7. Publicité

L'Application est gratuite et financée par la publicité. Elle affiche une publicité en plein écran lorsque l'Utilisateur l'ouvre à partir de son icône, sauf s'il a effectué l'achat « Supprimer les pubs » ou s'il avait installé l'Application lorsqu'elle était payante. Dans ces deux cas, l'Application ne demande pas de publicités.

Les publicités sont diffusées par Google (AdMob) dans la version de Google Play et dans celle de ONE store, et par Huawei (Petal Ads) dans la version de Huawei AppGallery. À cette fin, le composant publicitaire de chacune de ces entreprises, intégré à l'Application, collecte sur l'appareil et lui envoie les données suivantes :

- **Google :** l'adresse IP, à partir de laquelle la localisation approximative peut être estimée ; l'identifiant publicitaire d'Android et d'autres identifiants de l'application ou du compte ; les interactions avec l'Application et avec la publicité, ainsi que des informations de diagnostic et de performance.
- **Huawei :** l'identifiant publicitaire de l'appareil (OAID ou, si les services Google sont installés, celui de Google) ; la marque, le modèle, le système, la langue et d'autres caractéristiques de l'appareil ; l'adresse IP, à partir de laquelle la localisation approximative peut être estimée, et d'autres données du réseau ; les interactions avec la publicité, ainsi que les noms et les catégories des applications utilisées récemment.

L'Application ne fournit à ces entreprises aucun contenu de l'Utilisateur : ni les courriers électroniques, ni leurs destinataires ou pièces jointes, ni les mots de passe, ni les données de l'ordinateur, ni la fréquence cardiaque. L'Application n'affiche pas de publicité lors de la confirmation ni dans les avertissements. Le Fournisseur ne reçoit pas les données de chaque Utilisateur, mais uniquement des statistiques et des revenus agrégés.

Conformément à l'article 13 du règlement (UE) 2016/679 du Parlement européen et du Conseil du 27 avril 2016 (règlement général sur la protection des données), les informations suivantes sont fournies :

- **Finalité :** afficher des publicités, personnalisées ou non selon le choix de l'Utilisateur, mesurer leurs résultats et prévenir la fraude.
- **Base juridique :** le consentement de l'Utilisateur (article 6, paragraphe 1, point a), du règlement général sur la protection des données et article 22, paragraphe 2, de la loi espagnole 34/2002 du 11 juillet 2002 relative aux services de la société de l'information et au commerce électronique), que l'Application demande avant d'afficher la première publicité dans les pays où la loi l'exige. Certains fournisseurs de publicité invoquent en outre, pour certaines utilisations, leur propre intérêt légitime (article 6, paragraphe 1, point f), du même règlement) ; dans la demande de consentement de Google, ces utilisations sont désactivées et ne sont activées que si l'Utilisateur consent ou les active dans les options.
- **Retrait du consentement :** l'Utilisateur peut modifier son choix à tout moment au moyen du bouton « Confidentialité des publicités » de l'Application, sans que cela porte atteinte à la licéité du traitement antérieur. Il peut également supprimer ou réinitialiser l'identifiant publicitaire dans les réglages de son appareil.
- **Destinataires :** Google Ireland Limited, pour les utilisateurs de l'Espace économique européen et de la Suisse, et Aspiegel SE, société du groupe Huawei, pour les utilisateurs de l'Espace économique européen ; dans les autres pays, la société compétente de chaque groupe. Également les fournisseurs de publicité qui figurent dans la demande de consentement, choisis par Google dans les versions de Google Play et de ONE store. Tous traitent les données en tant que responsables du traitement, conformément à leurs propres politiques : https://policies.google.com/technologies/partner-sites et https://consumer.huawei.com/en/privacy/privacy-policy/.
- **Durée de conservation :** celle que fixe chacune de ces entreprises. Huawei déclare une durée d'un an pour les utilisateurs situés hors de la Chine continentale. Le Fournisseur ne conserve pas ces données.
- **Transferts internationaux :** Google peut traiter les données en dehors de l'Espace économique européen, avec les garanties qu'il décrit sur https://policies.google.com/privacy/frameworks. Huawei déclare conserver en Allemagne les données des utilisateurs d'Espagne et des autres pays de l'Espace économique européen (https://developer.huawei.com/consumer/en/doc/monetize/policy4-0000001146675575), et décrit sur https://consumer.huawei.com/en/privacy/privacy-policy/ les garanties qu'il applique aux transferts en dehors de cet Espace.

La version de l'Application distribuée sur GitHub et F-Droid ne contient ni publicité, ni achats, ni les composants de ces entreprises.

## 8. Données d'achat

L'achat « Supprimer les pubs », unique et facultatif, s'effectue via l'une des Boutiques, qui gère le paiement conformément à ses propres conditions et à sa propre politique de confidentialité. Le Fournisseur ne reçoit pas les informations de paiement de l'Utilisateur. Pour chaque commande, la Boutique concernée fournit au Fournisseur des données limitées, telles que le numéro de commande, la date, le montant et le pays de l'acheteur. À chaque ouverture, l'Application demande à la Boutique si l'achat figure dans le compte de l'Utilisateur et enregistre la réponse sur l'appareil. La présente section s'applique également aux commandes passées lorsque l'Application était payante.

Conformément à l'article 13 du règlement (UE) 2016/679 du Parlement européen et du Conseil du 27 avril 2016 (règlement général sur la protection des données), les informations suivantes sont fournies :

- **Finalité :** gérer les commandes et les remboursements et respecter les obligations comptables et fiscales du Fournisseur.
- **Base juridique :** l'exécution du contrat d'achat (article 6, paragraphe 1, point b), du règlement général sur la protection des données) et le respect des obligations légales du Fournisseur (article 6, paragraphe 1, point c)).
- **Durée de conservation :** la durée exigée par la législation fiscale ; en règle générale, quatre ans (article 66 de la loi générale fiscale espagnole). À l'issue de cette durée, les données sont supprimées.
- **Destinataires :** les données ne sont pas communiquées à des tiers, sauf obligation légale.

## 9. Droits de l'Utilisateur

L'Utilisateur peut exercer les droits d'accès, de rectification, d'effacement, de limitation du traitement, d'opposition et de portabilité, prévus aux articles 15 à 22 du règlement général sur la protection des données, en contactant le Fournisseur à l'adresse jotacomyn@gmail.com. L'Utilisateur peut également introduire une réclamation auprès de l'Agence espagnole de protection des données (www.aepd.es).

## 10. Contact

Toute question relative à la présente politique peut être adressée au Fournisseur à l'adresse jotacomyn@gmail.com ou en ouvrant un ticket sur https://github.com/javimentallab/DeadManShot/issues.
