'use strict';
app.controller('agencyTariffCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.emptyobject = {};

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.getTariffAgentName = function() {
        $http.get('app/agencyTariff/agentName').success(function(datas) {  
          $scope.agentNameList = datas.agentNameList;
        }).error(function(data) {
        });
    }; 
    
    $scope.getTariffAgentName();
    
    $scope.getActiveAgent = function(){
        $http.get('app/agencyTariff/activeAgentName').success(function(datas) {  
            $scope.activeAgentNameList = datas.activeAgentNameList;
          }).error(function(data) {
          });  
    };
    $scope.getActiveAgent();
    $scope.agencyTariffList = function() {
        var url = 'app/agencyTariff/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lAgencyTariffBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.agencyTariffList();
  /*  $scope.$watch('AgencyTariffData.agentId', function(newValue, oldValue) {
        if(newValue != ''){
            $http.post('app/agencyTariff/copyAgent',newValue).success(function(result) {
           
          //  $scope.onAddress($scope.AgencyTariffData.agentId);
            });
        }
       
    });*/
    $scope.fileUpload=function(){
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope :$scope
        });
    };
    
    $rootScope.uploadTariffFile = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    $rootScope.closeTariffDialog = function() {
        ngDialog.close();
     };
     
     $rootScope.uploadTariff =function(){
         ngDialog.close();
         var excelfile=$scope.excelfile;
         var fileExtension= excelfile.name;
         var fName=[];
         fName=fileExtension.split(".");
         for(var i=0;i<fName.length;i++){
             if(fName[i] == "xls" || fName[i] == "xlsx"){
                 var frmData=new FormData();
                 frmData.append("file",excelfile);
                 $.ajax({
                     type : "POST",
                     url : "app/agencyTariff/uploadfile",
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         if(result.success){
                             logger.logSuccess("File Uploaded Successfully");
                         }else{
                             logger.logError("Fail to Upload");    
                         }
                         
                         }
                    
                 });
             }
             
         }
     }
    $scope.agentId='';
    $scope.copyAgentId='';
    $scope.copyAgent = function(){
        if($scope.agentId==$scope.copyAgentId){
            logger.logError("Agent and CopyAgent Should Not Be Same");
        }else{
        $http.get('app/agencyTariff/copyAgent?agentId='+$scope.agentId+'&copyAgentId='+ $scope.copyAgentId+'&agencyTariffId='+$scope.agentId).success(function(datas) {  
           if(datas.success){
               $scope.rowCollection =datas.lAgencyTariffBean;
                logger.logSuccess("Copy Agency Tariff Details Success!");
               // $scope.agencyTariffList();
           }
          }).error(function(data) {
          });
        }
    };
    $scope.AgencyTariffData = {
            agencyTariffId:0,
            agentCode:'',
            agentName : '',
            agentAddress:'',
            service : '',
            voyage : '',
            pol : '',
            currency : '',
            companyName:'',
            companyAddress:'',
            location:'',
            principal:'',
            agreePeriod:'d',
            fromDate:'',
            toDate:'',
            effectiveDate:'',
            noticePeriod:'',
            paymentTerms:'both',
            attendanceFeesSSF:'',
            attendanceFeesNonSSF:'',
            agencyFeePaymentBasis:'call',
            agencyFeesSSF:'',
            agencyFeesNonSSF:'',
            commissionPaymentBasis:'Term',
            exportLadenSSF:'',
            exportLadenNonSSF:'',
            exportEmptySSF:'',
            exportEmptyNonSSF:'',
            importLandanSSF:'',
            importLandanNonSSF:'',
            importEmptySSF:'',
            importEmptyNonSSF:'',
            agencyConveyanceSSF:'',
            agencyConveyanceNonSSF:'',
            agencyConveyancePaymentBasis:'call',
            agencyCommunicationSSF:'',
            agencyCommunicationNonSSF:'',
            agencyCommunicationBasis:'call',
            othersSSF:'',
            othersNonSSF:'',
            othersPaymentBasis:'call',
            serviceName:'',
            noticePeriodType:'',
            editFix: true,
            files:[]
        };
    
    $scope.generateDatas = function(objAgencyTariffItem){  

    function formatDate(dateStr) {
        if (!dateStr) return '__________________________';

        // Convert dd/MM/yyyy → Date
        var parts = dateStr.split('/');
        var dateObj = new Date(parts[2], parts[1] - 1, parts[0]);

        return dateObj.toLocaleDateString('en-GB', {
            day: '2-digit',
            month: 'long',
            year: 'numeric'
        });
    }

    $scope.AgencyTariffData.agentName = objAgencyTariffItem.agentName;
    $scope.AgencyTariffData.fromDate =
        formatDate(objAgencyTariffItem.effectiveDate);

    $scope.AgencyTariffData.exportLadenSSF = objAgencyTariffItem.exportLaden;
    $scope.AgencyTariffData.exportEmptySSF = objAgencyTariffItem.exportEmty;
    $scope.AgencyTariffData.importLandanSSF = objAgencyTariffItem.importLaden;
    $scope.AgencyTariffData.importEmptySSF = objAgencyTariffItem.importEmty;
    $scope.AgencyTariffData.agencyFeesSSF = objAgencyTariffItem.agencyFees;
    $scope.AgencyTariffData.companyName = objAgencyTariffItem.managingOffice;

    $scope.agencyGenerateTariff = angular.copy($scope.AgencyTariffData);

    var genValue = {};
    genValue["agency"] = $scope.agencyGenerateTariff;

    $state.go(
        'app.finance.controlscreen.tariff.agencytariff.generate',
        { 'agencyView': angular.toJson(genValue) }
    );
};

    
    $scope.generateDatasMOS = function(objAgencyTariffItem){  
        var genValue={};
        $scope.AgencyTariffData.agentName = objAgencyTariffItem.agentName;
        $scope.AgencyTariffData.fromDate = objAgencyTariffItem.effectiveDate;
        $scope.AgencyTariffData.exportLadenSSF=objAgencyTariffItem.exportLaden;
        $scope.AgencyTariffData.exportEmptySSF=objAgencyTariffItem.exportEmty;       
        $scope.AgencyTariffData.importLandanSSF=objAgencyTariffItem.importLaden;
        $scope.AgencyTariffData.importEmptySSF=objAgencyTariffItem.importEmty;
        $scope.AgencyTariffData.agencyFeesSSF=objAgencyTariffItem.agencyFees;
        $scope.AgencyTariffData.companyName=objAgencyTariffItem.managingOffice;
        $scope.AgencyTariffData.pol=objAgencyTariffItem.pol;
        $scope.AgencyTariffData.agentAddress=objAgencyTariffItem.agentAddress;
        
        $scope.agencyGenerateTariff= angular.copy($scope.AgencyTariffData);     
        genValue["agency"]= $scope.agencyGenerateTariff;
        $state.go('app.finance.controlscreen.tariff.agencytariff.generatemos',({'agencyView':angular.toJson(genValue)}));
    };
    
    $scope.add = function() {
        $state.go('app.finance.controlscreen.tariff.agencytariff.add');
    };
$scope.onView=function(agentCode){
    var agencyTariffId=agentCode.agencyTariffId;
    var agentNameCopy=agentCode.agentName;
    $state.go('app.finance.controlscreen.tariff.agencytariff.view',{agentCode:agencyTariffId,agentName:agentNameCopy});
}
    $scope.editRow = function(agentCode) {
        var agencyTariffId=agentCode.agencyTariffId;
        var agentNameCopy=agentCode.agentName;
        var editAgent=true;
        $state.go('app.finance.controlscreen.tariff.agencytariff.edit',{agentCode:agencyTariffId,agentName:agentNameCopy,editAgent:editAgent});
    };
   
    $scope.deleteRow = function(agentCode, index) {
        var deleteAgencyTariffDetail = $window.confirm('Are you sure you want to delete?');
        if (deleteAgencyTariffDetail) {
            var myURL = 'app/agencyTariff/delete';
            $http({
                url : myURL,
                data : agentCode.agencyTariffId,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Agency Tariff Detail Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Agency Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Agency Tariff!");
            });
        }
    };
    
});
app.controller('agencyTariffViewCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, 
        $state, sharedProperties, $window, $timeout) {
  $scope.isViewDisable=true;
   var agentCode= $state.params.agentCode;
   var agentNameCopy=$state.params.agentName;
   $http.post('app/agencyTariff/edit',agentCode).success(function(result) {
       $scope.AgencyTariffData=result;
       $scope.AgencyTariffData.files=result.fileList;
       $scope.AgencyTariffData.agentId=agentNameCopy;
       if ($scope.AgencyTariffData.agreePeriod == 'd') {
           document.getElementById('fromdate').style.display = 'block';
           document.getElementById('todate').style.display = 'block';
           document.getElementById('effectivedate').style.display = 'none';
       }
       else { 
           document.getElementById('effectivedate').style.display = 'block';
           document.getElementById('fromdate').style.display = 'none';
           document.getElementById('todate').style.display = 'none';
           }       
   $scope.polList=result.tempPolList;
           $timeout(function() { // You might need this timeout to be sure its run after DOM render.   
               $("#txtPOL").multiselect({
                   maxHeight: 200,
                   includeSelectAllOption: true,
                   selectAllText: 'Select All',
                   enableFiltering: true,
                   enableCaseInsensitiveFiltering: true,
                   filterPlaceholder: 'Search'
               });
               $("#txtPOL").parent().find('.btn-group').addClass('p-l-15');
           }, 2, false); 
           $timeout(function() {
               $("#txtMloAgent").multiselect({
               maxHeight: 200,
               includeSelectAllOption: true,
               selectAllText: 'Select All',
               enableFiltering: true,
               enableCaseInsensitiveFiltering: true,
               filterPlaceholder: 'Search'
           });
           $("#txtMloAgent").parent().find('.btn-group').addClass('p-l-15');
       }, 2, false); 
           $timeout(function() {
               $("#txtSlotAgent").multiselect({
               maxHeight: 200,
               includeSelectAllOption: true,
               selectAllText: 'Select All',
               enableFiltering: true,
               enableCaseInsensitiveFiltering: true,
               filterPlaceholder: 'Search'
           });
           $("#txtSlotAgent").parent().find('.btn-group').addClass('p-l-15');
       }, 2, false); 
   $scope.mloList=result.tempMloList;
   $scope.slotList=result.tempSlotList;
   var polDetails =$scope.AgencyTariffData.pols;
   var customerDetails =$scope.AgencyTariffData.customer;
   var slotDetails= $scope.AgencyTariffData.slot;
     if(result.paymentTerms != null){
     $scope.AgencyTariffData.paymentTerms=result.paymentTerms.trim();
     }else{
         $scope.AgencyTariffData.paymentTerms="";
     }
     if(result.agencyFeePaymentBasis != null){
         $scope.AgencyTariffData.agencyFeePaymentBasis=result.agencyFeePaymentBasis.trim();
     }else{
         $scope.AgencyTariffData.agencyFeePaymentBasis="";
     }
   if(result.commissionPaymentBasis != null){
   $scope.AgencyTariffData.commissionPaymentBasis=result.commissionPaymentBasis.trim();
   }else{
       $scope.AgencyTariffData.commissionPaymentBasis="";
   }
   var noticePeriod=result.noticePeriodType;
   $scope.AgencyTariffData.noticePeriodType=noticePeriod.trim();
}).error(function(data) {

});
   $scope.cancelView=function(){
       $state.go('app.finance.controlscreen.tariff.agencytariff');
   }
   
});

