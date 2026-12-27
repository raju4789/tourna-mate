package com.tournament.management.observers;

import com.tournament.management.dto.AddMatchResultRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Publishes a match-result event to its registered observers.
 *
 * Observers are invoked synchronously on the caller's thread so that they participate
 * in the caller's {@code @Transactional} boundary and see the request-scoped audit
 * context ({@code UserContextHolder}). A failure in any observer therefore rolls back
 * the whole operation, which is the consistency guarantee the domain relies on.
 */
@Component
@Slf4j
public class MatchResultSubject {

    private final List<MatchResultObserver> observers = new CopyOnWriteArrayList<>();

    public void addObserver(MatchResultObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(MatchResultObserver observer) {
        observers.remove(observer);
    }

    public void notifyObserversSequentially(AddMatchResultRequest addMatchResultRequest) {
        for (MatchResultObserver observer : observers) {
            try {
                log.info("Notifying observer: {}", observer.getClass().getSimpleName());
                observer.update(addMatchResultRequest);
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e) {
                throw new RuntimeException("Error while notifying observer " + observer.getClass().getSimpleName(), e);
            }
        }
    }
}
