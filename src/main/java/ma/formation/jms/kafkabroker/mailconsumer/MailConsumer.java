package ma.formation.jms.kafkabroker.mailconsumer;

import lombok.extern.slf4j.Slf4j;
import ma.formation.jms.kafkabroker.model.Commande;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MailConsumer {

    @KafkaListener(topics = "commandes", groupId = "mail-group")
    public void recevoir(Commande commande) {
        log.info("Mail envoyé pour : {}", commande.getProduit());
    }
}