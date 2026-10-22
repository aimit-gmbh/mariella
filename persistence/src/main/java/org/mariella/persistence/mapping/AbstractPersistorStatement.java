package org.mariella.persistence.mapping;

import java.util.function.Consumer;

import org.mariella.persistence.database.Column;
import org.mariella.persistence.database.Converter;
import org.mariella.persistence.database.Parameter;
import org.mariella.persistence.database.Schema;
import org.mariella.persistence.database.Table;
import org.mariella.persistence.persistor.Row;

public abstract class AbstractPersistorStatement implements PersistorStatement {

    protected final Schema schema;
    protected final Table table;
    protected int nextParameterIndex = 1;

    public AbstractPersistorStatement(Schema schema, Table table) {
        this.schema = schema;
        this.table = table;
    }

    protected Parameter createParameter() {
        return schema.createParameter(nextParameterIndex++);
    }

    protected abstract String getSqlString(BuildCallback buildCallback);

    @Override
    @SuppressWarnings("unused")
    public String getSqlString() {
        nextParameterIndex = 1;
        return getSqlString((b, column) -> schema.createParameter(nextParameterIndex++).print(b));
    }

    @Override
    public String getSqlDebugString(Row parameters) {
        return getSqlString(
                (b, column) -> {
                    @SuppressWarnings("unchecked")
                    Converter<Object> converter = (Converter<Object>) column.converter();
                    b.append(converter.toString(parameters.getProperty(column)));
                });
    }

    @Override
    public Consumer<RowAndObject> getGeneratedColumnsCallback() {
        return null;
    }

    protected interface BuildCallback {
        void columnValue(StringBuilder b, Column column);
    }
}
