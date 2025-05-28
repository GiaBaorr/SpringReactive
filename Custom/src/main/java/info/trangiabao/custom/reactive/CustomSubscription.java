package info.trangiabao.custom.reactive;

import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class CustomSubscription implements Subscription {

    private Publisher<?> publisher;
    private Subscriber<?> subscriber;

    public CustomSubscription() {

    }

    public CustomSubscription(Publisher<?> publisher) {
        this.publisher = publisher;
    }

    public void setSubscriber(Subscriber<?> subscriber) {
        this.subscriber = subscriber;
    }

    @Override
    public void request(long l) {
        try {
            // get value
            Object value = publisher.peek();
            if (value != null) {
                this.subscriber.onNext();
            } else {
                this.subscriber.onComplete();
            }
        } catch (Exception ex) {
            this.subscriber.onError(ex);
        }
    }

    @Override
    public void cancel() {

    }
}
