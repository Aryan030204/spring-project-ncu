package com.eventcraft.service;

import com.eventcraft.model.Ticket;
import com.eventcraft.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    public List<Ticket> getTicketsByUser(Long userId) {
        return ticketRepository.findByUserId(userId);
    }

    public List<Ticket> getTicketsByEvent(Long eventId) {
        return ticketRepository.findByEventId(eventId);
    }

    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }

    public boolean hasUserBookedEvent(Long userId, Long eventId) {
        return ticketRepository.existsByUserIdAndEventId(userId, eventId);
    }

    public void cancelTicket(Long userId, Long eventId) {
        List<Ticket> tickets = ticketRepository.findByUserId(userId);
        for (Ticket ticket : tickets) {
            if (ticket.getEventId().equals(eventId)) {
                ticketRepository.delete(ticket);
                break;
            }
        }
    }
}

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
