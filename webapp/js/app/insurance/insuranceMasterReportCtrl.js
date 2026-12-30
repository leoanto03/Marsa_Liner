
app.controller('insuranceMasterReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, validationService, toaster, $stateParams) {

    $scope.ownnedVesselList = [];
    $scope.chartedVesselList = [];
    $scope.vesselList = [];

    $scope.ownerList = [];
    
    $scope.insurenceTypeList=[];
    $scope.rowCollection = [];
    $scope.rowCollection1 = [];
    $scope.rowCollection2 = [];
    $scope.rowCollection3 = [];
    $scope.rowCollection4 = [];
    $scope.rowCollection5 = [];
    $scope.rowCollection6 = [];
    $scope.rowCollection7 = [];
   
    $scope.vesselCode = '';
    
    $scope.insuranceMasterReport={
            ownerType:'',
            vesselCode:'',
            fromDate:'',
            toDate:'',
            insuranceType:''
    };

    $scope.isOwned = false;
    $scope.isCharted = false;

    function setOwnerType(ownerType) {
        $scope.isOwned = false;
        $scope.isCharted = false;
        if (ownerType == "S") {
            $scope.isOwned = true;
            $scope.vesselList = $scope.ownnedVesselList;
            $scope.insurenceTypeList=[{id:'1',text:'H&M'},{id:'2',text:'P&I'},{id:'3',text:'AWR'},{id:'4',text:'K&R/LOH'},{id:'5',text:'LOH'},{id:'6',text:'Class I&II'},{id:'7',text:'Class III'}]
        } else if (ownerType == "C") {
            $scope.isCharted = true;
            $scope.vesselList = $scope.chartedVesselList;
            $scope.insurenceTypeList=[{id:'1',text:'CL'}]
        }
    }

    $scope.changeOwner = function(ownerType) {
        $scope.insuranceMasterReport.vesselCode='';
        $scope.insuranceMasterReport.fromDate='';
        $scope.insuranceMasterReport.toDate='';
        $scope.insuranceMasterReport.insuranceType='';
        $scope.isEdit = false;
        $scope.vesselCode = '';
        $scope.lInsuranceMasterBean = [];
        setOwnerType(ownerType);
    };

    $scope.getDropDownValues = function() {
        $http.get('app/insurancemaster/getdropdowns').success(function(data) {
            if (data.success) {
                $scope.ownerList = data.lOwnerBean;
                $scope.chartedVesselList = data.mVesselList['T'];
                $scope.ownnedVesselList = data.mVesselList['S'];
            }
        }).error(function(data) {
        });
    };


    
    $scope.exportData=function(insuranceMasterReportForm){
      /*  if (new validationService().checkFormValidity(insuranceMasterReportForm)) {*/
        $http.post('app/insurancemaster/exportExcel',$scope.insuranceMasterReport).success(function(data) {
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
    $scope.getDropDownValues();
    
    
    $scope.search=function(insuranceMasterReportForm){
          $http.post('app/insurancemaster/search',$scope.insuranceMasterReport).success(function(data) {
              console.log(data);
              if (data.success) {
                  debugger; 
                  console.log(data.hmTypeList);
                  $scope.rowCollection = $scope.rowCollection.concat(data.hmTypeList);  
                  $scope.rowCollection1 = $scope.rowCollection1.concat(data.piTypeList); 
                  $scope.rowCollection2 = $scope.rowCollection2.concat(data.awrTypeList);   
                  $scope.rowCollection3 = $scope.rowCollection3.concat(data.knrlohTypeList);   
                  $scope.rowCollection4 = $scope.rowCollection4.concat(data.insuranceTypeLOHBean);   
                  $scope.rowCollection5 = $scope.rowCollection5.concat(data.clTypeList);
                  $scope.rowCollection6 = $scope.rowCollection6.concat(data.insuranceTypeClassOTBean);
                  $scope.rowCollection7 = $scope.rowCollection7.concat(data.insuranceTypeClassTBean);
                  
              }
          }).error(function(data) {
          
          });
    }
    
});