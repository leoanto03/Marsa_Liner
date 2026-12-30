'use strict';
app.controller('budgetAllocationCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.budgetAllocation = {
            vesselCode : '',
            vesselName : '',
            fromDate : '',
            toDate : '',
            allocatedTotalAmount :0.0,
            firstQuarterAmount : 0.0,
            secondQuarterAmount :0.0,
            thirdQuarterAmount : 0.0,
            fourthQuarterAmount : 0.0,
            budgetAllocationDtlBeanList:[]

    }
  //  $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;

    $scope.fileUpload=function(){
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope :$scope
        });
    };
  //  $scope.fileUpload();
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
     };
     
     $rootScope.uploadBudgetAllocation =function(){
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
                     url : "app/budgetallocation/uploadfile",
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
    
    $scope.getBudgetAllocationList = function(limit, offset) {
        var url = 'app/budgetallocation/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.budgetAllocationBeanList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.budgetAllocationBeanList);
                console.log($scope.rowCollection);
            }

        }).error(function(data) {

            logger.logError("Error Please Try Again");
        });

        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        sharedProperties.setObject($scope.emptyObject);

    };

    $scope.getBudgetAllocationList();
})

app.controller('budgetAllocationViewCtrl', function($scope, $rootScope, $stateParams, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    var path = $location.path();

    var splitPath = path.split("/");
    var selectedpath = splitPath[splitPath.length - 1];
    // alert("path"+selectedpath);
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.budgetAllocation = {
            vesselCode : '',
            vesselName : '',
            fromDate : '',
            toDate : '',
            allocatedTotalAmount :0.0,
            firstQuarterAmount : 0.0,
            secondQuarterAmount :0.0,
            thirdQuarterAmount : 0.0,
            fourthQuarterAmount : 0.0,
            budgetAllocationDtlBeanList:[]

    }
    $scope.budgetAllocationDtl = {
            budgetCode : '',
            budgetDesc : '',
            allocatedAmount:0.0,
            firstQuarterAmount:0.0,
            secondQuarterAmount:0.0,
            thirdQuarterAmount:0.0,
            fourthQuarterAmount:0.0

    }
    
    
    var purchaseData = selectedpath;
    $scope.budgetAllocation.vesselName = $stateParams.vesselName;
    $scope.budgetAllocation.fromDate = $stateParams.fromDate;
    $scope.budgetAllocation.toDate = $stateParams.toDate;
    console.log("budget allocation dtl request");
    console.log($scope.budgetAllocation);
    $http.post('app/budgetallocation/view', $scope.budgetAllocation).success(function(result) {
      console.log("budget allocation dtl");
      console.log(result);
      $scope.budgetAllocation=result;
    })
    
    $scope.cancel = function() {
        $location.path("/budgetallocation/list");
    };
    
})

app.controller('budgetAllocationUploadtrl', function($scope, $rootScope, $stateParams, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    $scope.budgetAllocation = {
            vesselCode : '',
            vesselName : '',
            fromDate : '',
            toDate : ''
           

    }
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });
    $scope.getVessel = function() {
        $http.get('app/budgetallocation/getVessel').success(function(datas) {
            console.log("vessel");
            console.log(datas);
            $scope.vesselList = datas;
        }).error(function(data) {
        });
    }
  $scope.getVessel(); 
  
    
})
