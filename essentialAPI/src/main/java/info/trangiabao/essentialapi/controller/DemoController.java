package info.trangiabao.essentialapi.controller;

import java.util.stream.Collectors;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
public class DemoController {

    @GetMapping(value = "/demo", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> demo() {
        Flux<String> f1 = Flux.just("AAA", "BB", "C", "DDDDD");

        return f1
            .log()
            .filter(s -> s.length() % 2 == 0);

        //onSubscribe([Synchronous Fuseable] FluxArray.ArrayConditionalSubscription) - Spring auto create publisher when we return flux at controller
        //request(1) - request 1 item from flux
        //onNext(AAA) - flux return AAA but it fail predicate -> get one more BB
        //onNext(BB)  - return BB.  request(1) mean subscriber want to get 1, do not care how many publisher provide
        //request(31) - 31 smart approach of spring
        //onNext(C)
        //onNext(DDDDD)
        //onComplete()
    }

    @GetMapping(value = "/demo2", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> demo2() {
        Flux<String> f1 = Flux.just("AAA", "BB", "AAA", "C", "DDDDD", "AAA");


        return f1
//            .distinctUntilChanged() // will not return 2 same value in a row
//            .distinct()
//            .map() // same as stream api
//            .flatMap(s -> Flux.just(s.split(""))) //return flux of char
//            .collect(Collectors.toList()) // return a mono of list
            //.concat(f2) // merge publisher
//            .thenMany(f2) //handle f1 then handle f2
//            .zipWith(f2, (x,y) -> x +"="+y) // combine value of flux
//            .collect(Collectors.summarizingInt(s -> s.length())) // mono of integer
            ;
    }

}
