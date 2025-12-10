export default (sequelize, Sequelize) => {
  return sequelize.define(
    'User',
    {
      id: {
        type: Sequelize.INTEGER,
        primaryKey: true,
        autoIncrement: true,
      },
      email: {
        type: Sequelize.STRING(150),
        allowNull: false,
        unique: true
      },
      hashedPassword: {
        type: Sequelize.STRING(180),
        allowNull: false,
      },
      hashedOneTimePassword: {
        type: Sequelize.STRING(70),
        defaultValue: null,
      }
    },
    {
      freezeTableName: true,
    }
  );
};
