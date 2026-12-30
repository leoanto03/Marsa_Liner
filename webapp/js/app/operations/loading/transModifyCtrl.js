
app.controller('transModifyCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;   
    $scope.showEmptyLabel = false;
    $scope.itemsByPage = 150;
    $scope.trans={voyageNo:'',
            vesselId:''}
    $scope.rowCollection=[];
    $scope.vesselList = [];
    $scope.dropdown=function(){
      var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
            var data={id:'ITT',text:'ITT'};
            $scope.vesselList.push(data);
        });
       
        
    }
    
    $scope.dropdown();
    $scope.voyageList = [];
    $scope.$watch('trans.vesselId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+ newValue).success(function(data) {
                $scope.voyageList = data;
                if(newValue == 'ITT'){
                    var data={id:'ITT',text:'ITT'};
                    $scope.voyageList.push(data);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
          
        } else {

            $scope.voyageList = [];
            $scope.trans.voyageNo = '';
        }
    });
    
    $scope.search=function(){

        $http.post('app/transModify/list', $scope.trans).success(function(data) {
            $scope.rowCollection = data.transModifyBean;

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    
    }
    
    $scope.deleteRow = function(obj) {
        ngDialog.openConfirm().then(function() {
        var myURL = 'app/transModify/delete';
        $http({
            url : myURL,
            data : obj,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if (data.success == true) {
               
                logger.logSuccess(data.message);
                $scope.search();
            } else
                logger.logError("Error in Delete TranshipmentBooking!");
        }).error(function(data) {
            logger.logError("Error in Delete TranshipmentBooking!");
        });

    }, function(reason) {
        console.log('Modal promise rejected. Reason: ', reason);
    });

};
});

