package org.mariella.test.model;

import jakarta.persistence.*;
import org.mariella.persistence.runtime.TrackedList;

import java.sql.Timestamp;

@jakarta.persistence.Entity
@Table(name = "RESOURCE")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "TYPE",
        discriminatorType = DiscriminatorType.STRING
)
public class Resource extends Entity {
    private String name;
    private String type;
    private Timestamp lastModified;
    private Folder parent;
    private TrackedList<Resource> children = new TrackedList<>(propertyChangeSupport, "children");


    @Column(name = "TYPE", insertable = false, updatable = false)
    public String getType() {
        return type;
    }

    public void setType(String name) {
        propertyChangeSupport.firePropertyChange("type", this.type, this.type = name);
    }

    @Column(name = "NAME")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        propertyChangeSupport.firePropertyChange("name", this.name, this.name = name);
    }

    @ManyToOne
    @JoinColumn(name = "PARENT_ID", referencedColumnName = "ID")
    public Folder getParent() {
        return parent;
    }

    public void setParent(Folder parent) {
        propertyChangeSupport.firePropertyChange("parent", this.parent, this.parent = parent);
    }

    @OneToMany(mappedBy = "parent")
    public TrackedList<Resource> getChildren() {
        return children;
    }

    @Column(name = "LAST_MODIFIED")
    public Timestamp getLastModified() {
        return lastModified;
    }

    public void setLastModified(Timestamp lastModified) {
        propertyChangeSupport.firePropertyChange("lastModified", this.lastModified, this.lastModified = lastModified);
    }

}

