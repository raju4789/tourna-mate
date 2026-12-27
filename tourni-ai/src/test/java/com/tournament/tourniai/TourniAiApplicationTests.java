package com.tournament.tourniai;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Smoke test. The external Config Server supplies Docker hostnames (e.g. a Zipkin
// endpoint templated with ${TEMPO_HOST}); resolve those placeholder variables to
// localhost so the context can start without any external service.
@SpringBootTest(properties = {
    "TEMPO_HOST=localhost",
    "LOKI_HOST=localhost",
    "PROMETHEUS_HOST=localhost"
})
class TourniAiApplicationTests {

	@Test
	void contextLoads() {
	}

}
