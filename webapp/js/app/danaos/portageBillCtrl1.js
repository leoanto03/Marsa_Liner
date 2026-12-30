'use strict';
app.controller('portagebillCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {
    
    
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.lpoData={
            lpoNo:'',
            lpoDate:'',
            vessel:'',
            department:'',
            delivery:'',
            duedate:'',
            deliverydate:'',
            suplier:''
    }
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.getlist=function(){
        var url = 'app/portagebill/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("portage bill");
            console.log(data);
            
          
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lpoList)) {
                console.log("portage bill");
                console.log(data);
                 $scope.rowCollection = $scope.rowCollection.concat(data.lpoList);
             }
        })
    }
    
   $scope.getlist();
 
})


app.controller('portagebillViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {
    var path = $location.path();
    
    var splitPath = path.split("/");
    var selectedpath= splitPath[splitPath.length - 1];  
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    
    $scope.lpoData={
            lpoNo:'',
            lpoDate:'',
            vessel:'',
            department:'',
                delivery:'',
                estdate:'',
                duedate:'',
                deliverydate:'',
                suplier:'',
                payment:'',
                ename:'',
                tnumber:'',
                vendor:'',
                vendorAddress:'',
                reference:'',
                designation:'',
                email:'',
                agent:'',
                agentAddress:'',
                item:'',
                product:'',
                unitPrice:'',
                cost:'',
                totalcost:'',
                netdiscount:'',
                netdiscountToal:''
                
                    
                        
                    
        
    }
    $scope.cancel = function() {
        $location.path("/portagebill/list");
    };

    var lpoNo=selectedpath;
$http.post('app/portagebill/view',lpoNo).success(function(result) {
    console.log("resultttt");
    console.log(result)
    $scope.lpoData.lpoNo=result.lpoNo;
    $scope.lpoData.vessel=result.vessel;
    $scope.lpoData.delivery=result.delivery;
    $scope.lpoData.estdate=result.estdate;
    $scope.lpoData.ename=result.ename;
    $scope.lpoData.vendor=result.vendor;
    $scope.lpoData.vendorAddress=result.vendorAddress;
    $scope.lpoData.lpoDate=result.lpoDate;
    $scope.lpoData.designation=result.designation;
    $scope.lpoData.reference=result.reference;
    $scope.lpoData.department=result.department;
    $scope.lpoData.duedate=result.duedate;
    $scope.lpoData.totalcost=result.totalcost;
   // $scope.lpoData.payment=result. $scope.lpoData.
    $scope.lpoData.designation=result.payment;
    $scope.lpoData.email=result.email;
    $scope.lpoData.agent=result.agent;
    $scope.lpoData.agentAddress=result.agentAddress;
    $scope.lpoData.netdiscount=result.netdiscount;
    $scope.lpoData.netdiscountToal=result.netdiscountToal;
    $scope.rowCollection = $scope.rowCollection.concat(result.lDetaillpo);
   
   
})
})

