package in.arya.journalApp.service;

import in.arya.journalApp.entity.User;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.springframework.test.context.ActiveProfiles;

import java.util.stream.Stream;

@ActiveProfiles("qa")
public class UserArgumentsProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(@SuppressWarnings("unused") ExtensionContext context)
            throws Exception{
        return Stream.of(
                Arguments.of(User.builder().username("amit").password("amit").build()),
                Arguments.of(User.builder().username("rakesh").password("rakesh").build()),
                Arguments.of(User.builder().username("suraj").password("").build())
        );
    }
}
