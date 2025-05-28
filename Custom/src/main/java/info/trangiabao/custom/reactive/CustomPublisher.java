package info.trangiabao.custom.reactive;

import java.util.List;

import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class CustomPublisher<T> implements Publisher<T> {

    private CustomSubscription subscription;
    private List<T> items;

    public CustomPublisher(List<T> items) {
        this.subscription = new CustomSubscription(this);
        this.items = items;
    }

    @Override
    public void subscribe(Subscriber<? super T> subscriber) {
        subscriber.onSubscribe(this.subscription);
        this.subscription.setSubscriber(subscriber);
        this.subscription.request(1);
    }

}
