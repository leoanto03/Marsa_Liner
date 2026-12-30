
app.controller('portwisescheduleReportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout) {
  
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.searchList = []; 
    $scope.bean = { fromDate:'', toDate : '', filePath: '',fileName:'', pol: '',pod: '',service:'',polportISO:'',podportISO:'',polportISOcode:'',podportISOcode:''}
    
    
    $scope.portwiseschedules = { fromDate:'', toDate : '', pol: '',pod: '',service:'',polportISO:'',podportISO:'',polportISOcode:'',podportISOcode:''}
    
    $('#tdr_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tdr_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.polList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
    });
    
    $scope.podList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.podList = datas;
    });
    
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
    }).error(function(datas) {
    });
    
    $scope.portISOList = [];
    $http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
        $scope.portISOList = datas;
    }).error(function(datas) {
    });
    
   
    $scope.$watch('portwiseschedules.polportISO',function(newValue,oldValue){
      //  $scope.portwiseschedules.polportISO = '';
    
        if(newValue != '' && newValue != null){
            angular.forEach($scope.portISOList, function (item, key){
                if(newValue == item.id)
                    $scope.portwiseschedules.polportISOcode = item.text;
                
            });
        }
        if($scope.portwiseschedules.polportISO!=''){
        $http.post('app/commonUtility/getPortByISO?portIso='+$scope.portwiseschedules.polportISOcode).success(function(datas) {
            $scope.polList = datas.selectList;
        });
        }
    }); 
   
   
    $scope.$watch('portwiseschedules.podportISO',function(newValue,oldValue){
      //  $scope.portwiseschedules.podportISO = '';
        if(newValue != '' && newValue != null){
            angular.forEach($scope.portISOList, function (item, key){
                if(newValue == item.id)
                    $scope.portwiseschedules.podportISOcode = item.text;
                    
            });
        }
        if($scope.portwiseschedules.podportISO!=''){
        $http.post('app/commonUtility/getPortByISO?portIso='+$scope.portwiseschedules.podportISOcode).success(function(datas) {
            $scope.podList = datas.selectList;
        });
        }
    }); 
   
   
        $scope.viewReport = function(){
            $scope.bean.fromDate = $('#fromDate').val();
            $scope.bean.toDate = $('#toDate').val();
            $scope.bean.pol=$scope.portwiseschedules.pol;
            $scope.bean.pod=$scope.portwiseschedules.pod;
            $scope.bean.service=$scope.portwiseschedules.service;
            if($scope.portwiseschedules.polportISOcode!='' && $scope.portwiseschedules.pol==''){
            $scope.bean.pol=$scope.portwiseschedules.polportISOcode;
            }
            if($scope.portwiseschedules.podportISOcode!='' && $scope.portwiseschedules.pod==''){
            $scope.bean.pod=$scope.portwiseschedules.podportISOcode;
            }
            if($scope.bean.fromDate != null && $scope.bean.fromDate != '' && $scope.bean.toDate !=null && $scope.bean.toDate != ''){
                $http.post('app/portschedulesreport/viewSubmitReport', $scope.bean).success(function(datas) {
                        if (datas.listBean != null && datas.listBean.length > 0) {
                            $scope.searchList = datas.listBean; 
                        }else{
                        	 logger.logError("No Records Found!..");	
                        }
                       }).error(function(datas) {
                   });
            }else {
            	/* if($scope.bean.pol =='' && $scope.bean.pod =='' && $scope.bean.toDate =='' && $scope.bean.fromDate == '' ){
                 	logger.logError("Please select port-pair and valid date range");
                 }
            else*/ if ($scope.bean.toDate =='' || $scope.bean.fromDate == '') {
                    logger.logError("Please select valid date range");
                } else if ($scope.bean.toDate =='' && $scope.bean.fromDate == '') {
                    logger.logError("Please select valid date range");
                }
            }
        }
        
        
        
     
        $scope.exportportwiseschedules = function(bean) {
            $scope.bean.fromDate = $('#fromDate').val();
            $scope.bean.toDate = $('#toDate').val();
            $scope.bean.pol=$scope.portwiseschedules.pol;
            $scope.bean.pod=$scope.portwiseschedules.pod;
            $scope.bean.service=$scope.portwiseschedules.service;
            if($scope.portwiseschedules.polportISOcode!='' && $scope.portwiseschedules.pol==''){
                $scope.bean.pol=$scope.portwiseschedules.polportISOcode;
                }
                if($scope.portwiseschedules.podportISOcode!='' && $scope.portwiseschedules.pod==''){
                $scope.bean.pod=$scope.portwiseschedules.podportISOcode;
                }
            if($scope.bean.fromDate != null && $scope.bean.fromDate != '' && $scope.bean.toDate !=null && $scope.bean.toDate != ''){
            $http.post('app/portschedulesreport/generateExcelReport', $scope.bean).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.bean.filePath="filePath/"+data.fileName;
                    $scope.bean.fileName=data.fileName;
                    $timeout(function(){ $('#excelExportportschedules').simulateClick('click')},100);
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            } else {
             /*   if ($scope.bean.toDate =='' || $scope.bean.fromDate == '') {
                    logger.logError("Please select valid date range");
                } else*/ if ($scope.bean.toDate =='' && $scope.bean.fromDate == '') {
                    logger.logError("Please select valid date range");
                }else if($scope.bean.portCode =='' && $scope.bean.toDate =='' && $scope.bean.fromDate == '' ){
                	logger.logError("Please select port and valid date range");
                }
            }
        }

    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
    $scope.formreset = function() {
        $scope.bean.fromDate = $('#fromDate').val();
        $scope.bean.toDate = $('#toDate').val();
        $scope.portwiseschedules.pol ='';
        $scope.portwiseschedules.pod = '';
        $scope.portwiseschedules.service= '';
        $scope.portwiseschedules.polportISOcode= '';
        $scope.portwiseschedules.podportISOcode= '';
        $scope.portwiseschedules.polportISO= '';
        $scope.portwiseschedules.podportISO= '';
        $scope.polList = [];
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.polList = datas;
        });
        
        $scope.podList = [];
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.podList = datas;
        });
        
    }
            
 });
