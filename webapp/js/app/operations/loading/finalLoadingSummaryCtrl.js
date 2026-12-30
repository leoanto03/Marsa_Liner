'use strict';
app.controller('finalLoadingSummaryCtrl', function($scope,$state, $rootScope, $http, $location,
        logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,finalLoadingSummaryService, $controller,$timeout,flsPolPodObject) {
    
    $scope.defaultvesselist=[];
    $scope.defaultvoyageList=[];
    
    
    $scope.finalloadingSummarylist={
            vessel :'',
            voyage :'',
            pol : '',
            pod : '',
            fpod : '',
            slot :'',
            subslot :'',
            service :'',
            activity:'',
            companyLocation :'',
            stack:'',
            mloshtname:'',
            vesselOperator:''
            
            
    }
    
    
    $scope.mloList = [];
    $scope.port = [];    
    $scope.vesselOperatorList =[];
    
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    
        
    /*$http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mloList = datas.lQuotationBean;
        $scope.cleardata('mloshortname_id');
    }).error(function(data) {
    });*/
    
    $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        $scope.mloList = datas;
        $scope.cleardata('mloshortname_id');
    }).error(function(datas) {
        $scope.mloList = [];
    });
    
    $http.get('app/TransQuotSel/getPort').success(function(datas) {
        $scope.port = datas;
        $scope.cleardata('fpod_id');
    }).error(function(data) {

    });
    
    $http.get('app/PurchaseQuote/getMloMaster').success(function(datas) {
            $scope.vesselOperatorList = datas.lQuotationBean;
        }).error(function(data) {

        });
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.generateSel('fpod_id');
    $scope.generateSel('mloshortname_id');
    
    
    
    
    $scope.getVesselList = function() {
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist=data.vesselList;
            $scope.vesselist  =data.vesselList;
        });
    };

    $scope.getVesselList();
    
    finalLoadingSummaryService.dropDownList().then(function(result) {
        $scope.defaultvoyageList=result.data.voyageList;
        $scope.voyageList = result.data.voyageList;
        $scope.slotList = result.data.slotList;
        $scope.subslotList = result.data.subslotList;
        
        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;     
        });

        
    });
    

    
    $scope.copyfinalloadingSummarylist={
            vessel :'',
            voyage :'',
            pol : '',
            pod : '',
            slot :'',
            service :'',
            activity:'',
            companyLocation :'',
            vesselOperator:''
    }
    
   
    $scope.cancel=function(){
        angular.copy($scope.copyfinalloadingSummarylist, $scope.finalloadingSummarylist);
        $scope.messageHeaderList=[];
        $scope.isSubmit=false;
    }
    
    
    
    $scope.$watch('finalloadingSummarylist.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue.id);
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.finalloadingSummarylist.voyage = ''
        }
    });
    $scope.$watch('vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        } else {
            $scope.voyage = '';
            $scope.finalloadingSummarylist.voyage = ''
        }
    });
    $scope.$watch('voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVessel(newValue.id);
            $scope.getVoyagePort(newValue.id);
            $scope.getfetchingActivityService(newValue.id);
        } else {
            $scope.vessel = '';
            $scope.finalloadingSummarylist.vessel = '';
            $scope.voyageList = $scope.defaultvoyageList;
        }
    });
    
    $scope.getVoyage = function(vesselCode) {
        finalLoadingSummaryService.voyageList(vesselCode).then(function(result) {
           $scope.voyageList = result.data;
        });
        
    }
    $scope.getVoyagePort = function(voyageCode) {
        finalLoadingSummaryService.port(voyageCode).then(function(result) {
            $scope.voyagePolList = [];
            $scope.voyagePodList = [];
            
            angular.forEach(result.data.listPolList, function(value, key) {
                $scope.voyagePolList.push(value.id);
            });
            
            $timeout(function() {
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');
            }, 2, false);

            angular.forEach(result.data.listPodList, function(value, key) {
                $scope.voyagePodList.push(value.id);
            });
            
            $timeout(function() {
                $('#pod').multiselect('deselectAll', false);
                $('#pod').multiselect('updateButtonText');
                $("#pod").multiselect('rebuild');
            }, 2, false);
            
            
        });
        
    }
    $scope.getVessel = function(voyageCode) {
        finalLoadingSummaryService.vessel(voyageCode).then(function(result) {
           $scope.vessel = result.data[0].id;
        });
    }
    
    $scope.getfetchingActivityService=function(voyageCode){
        var url='app/finalloadingsummary/fetchingActivityService?voyageCode='+voyageCode;
        $http.post(url).success(function(result) {
            if (result) {
                $scope.finalloadingSummarylist.service =result.objflsBean.service;
                $scope.finalloadingSummarylist.activity =result.objflsBean.activity;
                $scope.finalloadingSummarylist.companyLocation =result.objflsBean.companyLocation;
                 $scope.finalloadingSummarylist.vesselOperator =result.objflsBean.vesselOperator;
                
                
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    };
    
    $scope.polPodObject={
            polList :[],
            podList :[]
    };
    $scope.doSubmit=function(finalLoadingSummary,methodName){
        if (finalLoadingSummary.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (finalLoadingSummary.voyage === "") {
            logger.logError("Select Voyage!");
        } 
        
        else {
            var vessel=finalLoadingSummary.vessel.id;
            var voyage=finalLoadingSummary.voyage;
            var pol=finalLoadingSummary.pol;
            var pod=finalLoadingSummary.pod;
            var slot=finalLoadingSummary.slot;
           
            var subslot=finalLoadingSummary.subslot;
            var fpod= $scope.checkundefined(finalLoadingSummary.fpod)?'':finalLoadingSummary.fpod.join("','"); 
            var mloshtname=$scope.checkundefined(finalLoadingSummary.mloshtname)?'':finalLoadingSummary.mloshtname.join("','"); 
            
            var stack=finalLoadingSummary.stack;
            var d = new Date();
            $scope.polPodObject.polList=pol;
            $scope.polPodObject.podList=pod;
            flsPolPodObject.setPortObject($scope.polPodObject);
            console.log(flsPolPodObject.getPortObject())
            switch(methodName){
            case 'submitView':
                $state.go('app.operations.loading.finalloadingsummaryview',({ 'vessel': vessel,'voyage':voyage,'slot':slot,'stack':stack,'sid':0,'sec':d.getMilliseconds(),'fpod': fpod,'subslot': subslot,'mloshtname': mloshtname}));
                break;
            case 'submitView1':
                $state.go('app.operations.loading.finalloadingsummaryview',({ 'vessel': vessel,'voyage':voyage,'slot':slot,'stack':stack,'sid':1,'sec':d.getMilliseconds(),'fpod': fpod,'subslot': subslot,'mloshtname': mloshtname}));
                break;
            case 'containerMap' :
                $state.go('app.operations.loading.finalloadingsummaryContainer',({ 'vessel': vessel,'voyage':voyage,'slot':slot,'stack':stack,'method' : 0,'fpod': fpod,'subslot': subslot,'mloshtname': mloshtname}));
                break;
            case 'tscontainerMap' :
                $state.go('app.operations.loading.finalloadingsummaryContainer',({ 'vessel': vessel,'voyage':voyage,'slot':slot,'stack':stack,'method' : 1,'fpod': fpod,'subslot': subslot,'mloshtname': mloshtname}));
                break;    
                
            }
        }
    }
    
    $scope.doSubmit1=function(finalLoadingSummary,methodName){
        if (finalLoadingSummary.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (finalLoadingSummary.voyage === "") {
            logger.logError("Select Voyage!");
        } else if (finalLoadingSummary.pol === "") {
            logger.logError("Select Pol!");
        } else if (finalLoadingSummary.pol === finalLoadingSummary.pod ) {
            logger.logError("Pol and Pod Should Not Be Same!");
        }
        
        else {
            var vessel=finalLoadingSummary.vessel.id;
            var voyage=finalLoadingSummary.voyage;
            var pol=finalLoadingSummary.pol;
            var pod=finalLoadingSummary.pod;
            var slot=finalLoadingSummary.slot;
            var stack=finalLoadingSummary.stack;
            switch(methodName){
                
            case 'flsHistory' :
                $state.go('app.operations.loading.finalloadingsummaryhistory',({ 'vessel': vessel,'voyage':voyage,'pol':pol,'pod':pod,'slot':slot,'stack':stack}));
                break;
            }
        }
    }
    
    $("#pol").multiselect({
        maxHeight: 200,
        width: 412,
        includeSelectAllOption: true,
        disableIfEmpty: true,
      });
    
    $("#pod").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
      });
    $(".multiselect").addClass("width_100 input-sm line-height-5");
    
});

app.factory('finalLoadingSummaryService',function($http){
    
    return {
        dropDownList :function(){
            return $http.get('app/loadingSummary/dropDownList').then(function(result){
                return result;
            });
        },
        voyageList :function(vesselCode){
            var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        vessel :function(voyageCode){
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        port : function(voyageCode){
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result){
                return result;
            });
        }
    }
    
    
});
