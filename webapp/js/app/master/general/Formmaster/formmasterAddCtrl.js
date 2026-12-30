'use strict';
app.controller('formmasterAddCtrl', function($scope, $rootScope, $http, $location, $injector, logger, utilsService,$state,sharedProperties,$window) {
   
    
    
    var $validationProvider = $injector.get('$validation');
    
    $scope.formmasterData = {
            checkValid : $validationProvider.checkValid,
            submit : function(form) {
                $validationProvider.validate(form).success($scope.success).error($scope.error);
                console.log(sharedProperties.getErrorObject());
                logger.logErrorHtml(sharedProperties.getErrorObject());
            },
            formName : ''
    }
    
});