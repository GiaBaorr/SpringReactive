package info.trangiabao.custom.reactive;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class CustomSubscriber<T> implements Subscriber<T> {

    private Subscription subscription;

    @Override
    public void onSubscribe(Subscription subscription) {
        System.out.println("Inside subscriber - onSubscribe");
        this.subscription = subscription;
        subscription.request(1);
    }

    @Override
    public void onNext(T t) {
        System.out.println("Inside subscriber - onNext: " + t.toString());
        this.subscription.request(1);
    }

    @Override
    public void onError(Throwable throwable) {
        System.out.println("Inside subscriber - onError: " + throwable.toString());
    }

    @Override
    public void onComplete() {
        System.out.println("Inside subscriber - onComplete");
    }
}
