package info.trangiabao.client.controller;

import java.util.List;
import java.util.stream.Stream;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
public class DemoController {

    @GetMapping("/demo")
    public void demo() {
        var f1 = Flux.just(1, 2, 3, 4, 5);

        // right after subscribe -> publisher has reference to subscriber
        // then publisher give subscriber subscription object = onSubscribe function
        // with subscription object subscriber can request data from publisher

        f1.subscribe(new Subscriber<Integer>() {
            private Subscription subscription;

            @Override
            public void onSubscribe(Subscription subscription) {
                // subscriber request data through subscription
                this.subscription = subscription;
                subscription.request(10);
            }

            @Override
            public void onNext(Integer integer) {
                // Error insinde this subscriber will not trigger the onError function
                this.subscription.request(10);
            }

            @Override
            public void onError(Throwable throwable) {
                // publisher call this function to notify the subscriber about an error from the publisher not error from the subscriber
            }

            @Override
            public void onComplete() {
                // publisher notify to subscriber
            }
        });



    }

    public void createPublisher() {
        var f2 = Flux.fromStream(Stream.of(1, 2, 3, 4, 5));
        var f3 = Flux.fromIterable(List.of(1, 2, 3, 4, 5));
        var f4 = Flux.empty();

        var m1 = Mono.just(1);
    }

}
