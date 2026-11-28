
/*
 * PHILIPS BUSCHFUNK
 * Gemeinsame App-Funktionen
 *
 * Die Anmeldung, Mitarbeiterverwaltung und Nachrichten
 * werden später mit dem sicheren Backend verbunden.
 */

// WhatsApp-Einladung vorbereiten
function buildWhatsAppInviteUrl(phoneNumber, inviteUrl) {

  // Telefonnummer bereinigen
  const phone = String(phoneNumber || "")
    .replace(/[^0-9]/g, "");

  // Einladungslink prüfen
  const link = String(inviteUrl || "").trim();

  if (!phone) {
    throw new Error("Bitte eine gültige Handynummer eingeben.");
  }

  if (!/^https:\/\//i.test(link)) {
    throw new Error("Der Einladungslink muss mit https:// beginnen.");
  }

  // Nachricht erstellen
  const message =
    "Hallo! Du bist zum Philips Buschfunk eingeladen.\n\n" +
    "Über diesen persönlichen Link kannst du dein Konto erstellen " +
    "und dein eigenes Passwort festlegen:\n\n" +
    link +
    "\n\nDer Einladungslink ist einmalig verwendbar und läuft nach 48 Stunden ab.";

  // WhatsApp-Link erzeugen
  return (
    "https://wa.me/" +
    phone +
    "?text=" +
    encodeURIComponent(message)
  );
}


// WhatsApp öffnen
function inviteEmployeeByWhatsApp(phoneNumber, inviteUrl) {

  const whatsappUrl = buildWhatsAppInviteUrl(
    phoneNumber,
    inviteUrl
  );

  window.location.href = whatsappUrl;
}


// Telefonnummer überprüfen
function isValidPhoneNumber(phoneNumber) {

  const phone = String(phoneNumber || "")
    .replace(/[\s()+-]/g, "");

  return /^[0-9]{7,15}$/.test(phone);
}


// Mitarbeiter-Namen überprüfen
function isValidEmployeeName(name) {

  return (
    typeof name === "string" &&
    name.trim().length >= 2
  );
}


// Hinweis für noch nicht verbundene Funktionen
function showBackendNotice() {

  alert(
    "Diese Funktion wird freigeschaltet, " +
    "sobald der sichere Server verbunden ist."
  );

}
