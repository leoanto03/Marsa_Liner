
app.controller('insClaimReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, validationService, toaster, $stateParams) {

    $scope.vesselList = [];
   
    
    $scope.insuranceClaimReport={
            fromDate:'',
            toDate:''
    };


    /*$scope.getDropDownValues = function() {
        $http.get('app/insurancemaster/getdropdowns').success(function(data) {
            if (data.success) {
                $scope.ownerList = data.lOwnerBean;
                $scope.chartedVesselList = data.mVesselList['T'];
                $scope.ownnedVesselList = data.mVesselList['S'];
            }
        }).error(function(data) {
        });
    };*/


    
    $scope.exportData=function(insuranceClaimReportForm){
      /*  if (new validationService().checkFormValidity(insuranceClaimReportForm)) {*/
        $http.post('app/insclaim/exportExcel',$scope.insuranceClaimReport).success(function(data) {
            console.log(data);
            if (data.success) {
                $("#tbPdfExport").bind('click', function () {
                    //  alert('clicked');
                    isExported=true;
                   });
                  $('#tbPdfExport').simulateClick('click');
                  
            }
        }).error(function(data) {
        
        });
        $.fn.simulateClick = function() {
            return this.each(function() {
        if('createEvent' in document) {
            var doc = this.ownerDocument,
                evt = doc.createEvent('MouseEvents');
            evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
            this.dispatchEvent(evt);
        } else {
            this.click(); // IE
        }
        });
        }
       
    }
   // $scope.getDropDownValues();

    
});