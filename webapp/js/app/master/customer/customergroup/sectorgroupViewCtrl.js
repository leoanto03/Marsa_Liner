'use strict';
app.controller('sectorgroupViewCtrl', function($scope, $rootScope, $http, $location,$injector, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {

    $scope.customerList=[];
    $scope.CustomerGroupData = {
            customercode:'',
            customergroupname:'',
            user:'',
            customergroupcode:'',
            customergroupid:'',
        isEdit:true
    };
    $scope.customerList=[];
    $scope.user = [];
    $scope.usrSelectedList=[];
    $scope.rowCollection = [];
    var usrSelectedList=[];
    
    
    $scope.CustomerGroupResultData = {
             selected:[],
             
             customerBean:'',
             unselected:[]
     };
    
    $scope.getCustomerGroupNameList = function(){
        var url = 'app/customergroup/sectoreditlist';
        $http.get(url).success(function(data) {         
            if (data.success == true) {
                $scope.customerGroupList = data.lcustomergroupBean;
            }else{
                $scope.customerGroupList = [];
            }
        });
    }
    $scope.getCustomerGroupNameList();
    
    
    /**
     * auto suggest text box for Group Name
     */
    $scope.fetchSelectedCustomerGroupName= function($model,CustomerGroupData){
        if($scope.customerGroupList.length>0){
            angular.forEach($scope.customerGroupList, function(key,index){
                debugger;
                if ($model === key.customergroupname){
                    CustomerGroupData.customergroupname = key.customergroupname;    
                }else{
                    CustomerGroupData.customergroupname=$model;
                }  
            })
        }else{
            CustomerGroupData.customergroupname=$model;
        }
        return CustomerGroupData.customergroupname;
      }
    

    //Cancel
    $scope.cancel = function() {
        $location.path("/sector/sectorgroup");
    }; 
  
    
    $('#checkboxLabel').on('change', 'input[type=checkbox]', function() {
      
        if (!$(this).is(':checked')) {
            var id = $(this).attr('code');  
            $('input:checkbox[code="' + id + '" ]').attr( 'isSelected',false);
        }   
        if($(this).is(':checked'))
            {
            var id = $(this).attr('code');
            $('input:checkbox[code="' + id + '" ]').attr( 'isSelected',true);
            }
   
      });
   
    /**
     * Edit Functionality
     */
    var customergroupcode=$location.search().customergroupcode;
    
    var myURL = 'app/customergroup/editsector';
    $http({
       url : myURL,
        data : customergroupcode,
        method : 'post',
        dataType : 'json',
        headers : {
            'Accept' : 'application/json',
            'Content-Type' : 'application/json'
        }
   }).success(function(result) {
       console.log($scope.CustomerGroupData)
       console.log(result.lcustomergroupBean)
       
   /*    if(result.customerBean.customergroupname=='FRT')
           {
           $scope.CustomerGroupData.customergroupname ='Freight Income';

           }else if(result.customerBean.customergroupname=='OTH INC'){
               $scope.CustomerGroupData.customergroupname ='Other Income';
           }else if(result.customerBean.customergroupname=='THC INC'){
               $scope.CustomerGroupData.customergroupname ='THC Income';
           }else if(result.customerBean.customergroupname=='ADMIN'){
               $scope.CustomerGroupData.customergroupname ='Agency Income';
           }else if(result.customerBean.customergroupname=='BUNKER'){
               $scope.CustomerGroupData.customergroupname ='Bunkers';
           }
           else if(result.customerBean.customergroupname=='CHIRE'){
               $scope.CustomerGroupData.customergroupname ='Charter Hire';
           }else if(result.customerBean.customergroupname=='JV SHARE'){
               $scope.CustomerGroupData.customergroupname ='JV SHARE';
           }else if(result.customerBean.customergroupname=='OTH EXP'){
               $scope.CustomerGroupData.customergroupname ='Other Expenses - Misc Exp';
           }
           else if(result.customerBean.customergroupname=='THC EXP'){
               $scope.CustomerGroupData.customergroupname ='THC Expense';
           }*/
       $scope.CustomerGroupData.customergroupname=result.customerBean.customergroupname;
       $scope.CustomerGroupData.customergroupid = result.customerBean.customergroupid;
       $scope.CustomerGroupData.isEdit = result.customerBean.isEdit;
       
       usrSelectedList=result.lcustomergroupBean;
       console.log("usrSelectedList*******************************************");
       console.log(usrSelectedList);
       
   }).error(function(data) {
   });
    

    /**
     * checkbox List for customer
     */
    $scope.getCustomerCheckboxList = function() { 
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/customergroup/sectorDetailListView';
        var myURL = 'app/customergroup/sectorDetailListView';
           $http({
               url : myURL,
               data : customergroupcode,
               method : 'post',
               dataType : 'json',
               headers : {
                   'Accept' : 'application/json',
                   'Content-Type' : 'application/json'
               }
           }).success(function(data) {
            if (data.success == true) {
                $scope.customerList=data.lcustomergroupBean;
                $("#checkboxLabel").html("");
                   $.each(data.lcustomergroupBean, function(i, record) {                
                      $("#checkboxLabel").append("<lable id='chk-" + i +   "' code='" + record.customercode  + "' name='" + record.customername + "' /> "+ (i+1) +' .  ' +record.customername +"<br>");
                    });
                   
            }       
           }).error(function(data) {
               logger.logSuccess("Error in Delete Asset Master!");
           });        
    };
    
    $scope.getCustomerCheckboxList();
    
});