
const mailForm = (receiverName, mailText) => {
    return `Hallo ${receiverName},

${mailText}

Mit freundlichen Grüßen
Ihr CarTracker-Bot`;
};

export const oneTimePasswordText = (receiverName, oneTimePassword) => {
    return mailForm(
        receiverName,
        `Ihr Eimalpasswort ist:
${oneTimePassword}

Vorsicht: Teilen Sie dieses Passwort mit niemanden!
Drücken Sie in der App bei der Anmeldung auf 'Passwort vergessen?'. Dort können Sie sich dann authentifizieren und ein neues Passwort vergeben.

Sollten Sie nicht das Einmalpasswort beantragt haben, können Sie diese Naricht ignorieren.`
    );
};


