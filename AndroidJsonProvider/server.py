from flask import Flask, request, jsonify
from flask_sqlalchemy import SQLAlchemy

app = Flask(__name__)
# Configure the database URI (SQLite in this example)
app.config['SQLALCHEMY_DATABASE_URI'] = 'sqlite:///server_db.db'
app.config['SQLALCHEMY_TRACK_MODIFICATIONS'] = False

db = SQLAlchemy(app)


# ------------------------- Models ------------------------- #

class User(db.Model):
    __tablename__ = "users"
    id = db.Column(db.Integer, primary_key=True)
    username = db.Column(db.String(80), unique=True, nullable=False)
    password = db.Column(db.String(128), nullable=False)  # Store hash here
    age = db.Column(db.Integer, nullable=False)
    tip_user = db.Column(db.String(10), nullable=False)   # 'student' or 'admin'

    def to_dict(self):
        return {
            "id": self.id,
            "username": self.username,
            "age": self.age,
            "tip_user": self.tip_user
        }

class UserModule(db.Model):
    __tablename__ = "users_module"
    id = db.Column(db.Integer, primary_key=True)
    id_user = db.Column(db.Integer, db.ForeignKey('users.id'), nullable=False)
    id_module = db.Column(db.Integer, nullable=False)  # Could reference a Module table if available
    type = db.Column(db.String(20))  # e.g. 'liked', 'disliked', 'not'
    check_studied = db.Column(db.Boolean, default=False)

    user = db.relationship("User", backref=db.backref("user_modules", lazy=True))

    def to_dict(self):
        return {
            "id": self.id,
            "id_user": self.id_user,
            "id_module": self.id_module,
            "type": self.type,
            "check_studied": self.check_studied
        }

class UserTest(db.Model):
    __tablename__ = "users_tests"
    id = db.Column(db.Integer, primary_key=True)
    id_user = db.Column(db.Integer, db.ForeignKey('users.id'), nullable=False)
    id_test = db.Column(db.Integer, nullable=False)  # Could reference a Test table if available
    scor = db.Column(db.Float)

    user = db.relationship("User", backref=db.backref("user_tests", lazy=True))

    def to_dict(self):
        return {
            "id": self.id,
            "id_user": self.id_user,
            "id_test": self.id_test,
            "scor": self.scor
        }

# ------------------------- CRUD Endpoints ------------------------- #

# ------------- CRUD for Users ------------- #

@app.route('/users', methods=['GET'])
def get_users():
    users = User.query.all()
    return jsonify([user.to_dict() for user in users])

@app.route("/users/login", methods=["POST"])
def login_user():
    data = request.get_json()

    print(data)

    username = data.get("username")
    password = data.get("password")

    user = User.query.filter_by(username=username, password=password).first()
    if user:
        return jsonify(user.to_dict()), 200
    else:
        return jsonify({"message": "Invalid credentials"}), 401

@app.route('/users', methods=['POST'])
def create_user():
    data = request.get_json()
    # In production, hash the password before storing it!
    new_user = User(
        username=data['username'],
        password=data['password'],
        age=data['age'],
        tip_user=data['tip_user']
    )
    db.session.add(new_user)
    db.session.commit()
    return jsonify(new_user.to_dict()), 201

@app.route('/users/<int:user_id>', methods=['GET'])
def get_user(user_id):
    user = User.query.get_or_404(user_id)
    return jsonify(user.to_dict())

@app.route('/users/<int:user_id>', methods=['PUT'])
def update_user(user_id):
    user = User.query.get_or_404(user_id)
    data = request.get_json()
    user.username = data.get('username', user.username)
    # If updating the password, be sure to hash it.
    user.password = data.get('password', user.password)
    user.age = data.get('age', user.age)
    user.tip_user = data.get('tip_user', user.tip_user)
    db.session.commit()
    return jsonify(user.to_dict())

@app.route('/users/<int:user_id>', methods=['DELETE'])
def delete_user(user_id):
    user = User.query.get_or_404(user_id)
    db.session.delete(user)
    db.session.commit()
    return jsonify({"message": "User deleted"}), 200

# ------------- CRUD for Users_module ------------- #

@app.route('/user-modules', methods=['GET'])
def get_user_modules():
    modules = UserModule.query.all()
    return jsonify([um.to_dict() for um in modules])

@app.route('/user-modules', methods=['POST'])
def create_user_module():
    data = request.get_json()
    new_um = UserModule(
        id_user=data['id_user'],
        id_module=data['id_module'],
        type=data.get('type'),
        check_studied=data.get('check_studied', False)
    )
    db.session.add(new_um)
    db.session.commit()
    return jsonify(new_um.to_dict()), 201

@app.route('/user-modules/<int:um_id>', methods=['GET'])
def get_user_module(um_id):
    um = UserModule.query.get_or_404(um_id)
    return jsonify(um.to_dict())

@app.route('/user-modules/<int:um_id>', methods=['PUT'])
def update_user_module(um_id):
    um = UserModule.query.get_or_404(um_id)
    data = request.get_json()
    um.id_user = data.get('id_user', um.id_user)
    um.id_module = data.get('id_module', um.id_module)
    um.type = data.get('type', um.type)
    um.check_studied = data.get('check_studied', um.check_studied)
    db.session.commit()
    return jsonify(um.to_dict())

@app.route('/user-modules/<int:um_id>', methods=['DELETE'])
def delete_user_module(um_id):
    um = UserModule.query.get_or_404(um_id)
    db.session.delete(um)
    db.session.commit()
    return jsonify({"message": "User module record deleted"}), 200

# ------------- CRUD for Users_tests ------------- #

@app.route('/user-tests', methods=['GET'])
def get_user_tests():
    tests = UserTest.query.all()
    return jsonify([ut.to_dict() for ut in tests])

@app.route('/user-tests', methods=['POST'])
def create_user_test():
    data = request.get_json()
    new_ut = UserTest(
        id_user=data['id_user'],
        id_test=data['id_test'],
        scor=data.get('scor')
    )
    db.session.add(new_ut)
    db.session.commit()
    return jsonify(new_ut.to_dict()), 201

@app.route('/user-tests/<int:ut_id>', methods=['GET'])
def get_user_test(ut_id):
    ut = UserTest.query.get_or_404(ut_id)
    return jsonify(ut.to_dict())

@app.route('/user-tests/<int:ut_id>', methods=['PUT'])
def update_user_test(ut_id):
    ut = UserTest.query.get_or_404(ut_id)
    data = request.get_json()
    ut.id_user = data.get('id_user', ut.id_user)
    ut.id_test = data.get('id_test', ut.id_test)
    ut.scor = data.get('scor', ut.scor)
    db.session.commit()
    return jsonify(ut.to_dict())

@app.route('/user-tests/<int:ut_id>', methods=['DELETE'])
def delete_user_test(ut_id):
    ut = UserTest.query.get_or_404(ut_id)
    db.session.delete(ut)
    db.session.commit()
    return jsonify({"message": "User test record deleted"}), 200

# ------------------------------------------------------------- #

if __name__ == '__main__':
    # Create tables if they do not exist
    
    with app.app_context():
        db.create_all()
    
    

    app.run(debug=True)
