'use strict';
app.controller('bookingDeleteCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $filter, 
        $modal, utilsService, sharedProperties, $state, $controller,bookingDeleteService,
        validationService, toaster, $timeout) {
    $scope.select = true;
    $scope.bookingRequest = {
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
    };
    $scope.vesselList =[];
    $scope.defaultvesselList =[];
    $scope.voyageList =[];
    
    $("#pol").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            polList();
            
        }
      });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    
    
    
    $scope.cancel = function() {
        $state.go('app.salesmarketing.bookingrequest.list');
    };

    $scope.getDropdownvalue = function() {
        $http.get('booking/request/dropdownLists?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
            $scope.defaultvesselList = angular.copy($scope.vesselList);
        });
    };

    $scope.getDropdownvalue();

    $scope.onChangeVessel = function(vesselId) {
      $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
        $scope.voyageList = data;
        });
    };

    $scope.$watch('bookingRequest.vesselId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.onChangeVessel($scope.bookingRequest.vesselId);
        } else {
            $scope.voyageNo = '';
            $scope.bookingRequest.voyageNo = '';
            if($scope.bookingRequest.vesselId ==''){
                $scope.voyageList = $scope.defaultvoyageList;
            }
        }
    });
    //on change of voyage
    $scope.$watch('bookingRequest.voyageNo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
        $scope.getVoyageDropDownList();
        var selectedItem = $filter('filter')($scope.voyageList, { id: $scope.bookingRequest.voyageNo }, true)[0];
        $scope.bookingRequest.sectorId = selectedItem.sectorId;
        } else {
            $scope.bookingRequest.sectorId = ''
            $scope.sectorList = [];
        }
            });


    function BookingFilter(vesselId, voyageId, pol) {
        this.vesselId = vesselId;
        this.voyageId = voyageId;
        this.pol = pol;
    } 
    
    function polList() {
        if($scope.pol.length > 0){    
            var bookingFilter = new BookingFilter($scope.bookingRequest.vesselId,$scope.bookingRequest.voyageNo,$scope.pol);
            $scope.bookResult = bookingDeleteService.getPolBasedBookings(bookingFilter);
            $scope.bookResult.then(function(data) {
                console.log(data);
                $scope.rowCollection = data.bookingRequest;
            });
        }else{
            $scope.rowCollection = [];  
        }
      };

    $scope.$watch('pod', function(newValue, oldValue) {
        if (newValue != '' && newValue!=undefined) {
            var polSelec = angular.copy($scope.pol);
            polSelec = polSelec.split("-");
            var podSelec = angular.copy(newValue);
            podSelec = podSelec.split("-");
            if(Number(podSelec[0]) > Number(polSelec[0])){
                bookingDeleteService.filterPolPodBased (bookingHandson,$scope.pol,newValue,$filter);
            }else{
                $scope.pod = '';
                $scope.rowCollection = [];
            }
        }
        else{
            $scope.pod = '';
        }
    });

    $scope.getVoyageDropDownList = function(){
        $http.get('booking/request/voyageBasedList?vesselId=' + $scope.bookingRequest.vesselId + '&voyageId=' + $scope.bookingRequest.voyageNo).success(function(data){
            //   $scope.onChangeVoyage(data);
               $scope.polList=[];
               $scope.hansonpod = [];
               $scope.podList=[];
               $scope.polList=[];
               if(data.bookingRequestHeader !=null){
               $scope.bookingRequest.bookingRequestNo = data.bookingRequestHeader.bookingRequestNo;
               }
               $scope.hansonpod = data.podList;
               
               angular.forEach(data.podList, function(value, key) {
                   $scope.podList.push(value.portCode);
               });

               $scope.hansonpol = data.portList;
               $scope.hansonpol = [];
               angular.forEach(data.portList, function(value, key) {
                   $scope.polList.push(value.portCode);
               });
               $timeout(function() {
                   $('#pol').multiselect('deselectAll', false);
                   $('#pol').multiselect('updateButtonText');
                   $("#pol").multiselect('rebuild');
               }, 2, false);

           });
       };

    
        $scope.deleteAll = function(){
                  var objWholeData = {
                          'bookingRequestHeader' : $scope.bookingRequest,
                          'bookingRequest' : $scope.rowCollection
                      };
        ngDialog.openConfirm().then(function() {
                var deleteurl = 'booking/request/deleteAllBooking';
                $http.post(deleteurl, objWholeData).success(function(result) {
                    console.log(result);
                    if (result.success) {
                        logger.logSuccess("Booking Request Deleted Sucessfully");
                        $scope.rowCollection = [];
                        polList()
                    } else {
                        logger.logError("Booking Request Not Deleted");
                    }
                });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
        }
        
        $scope.selectAll =function(val){
            angular.forEach($scope.rowCollection,function(key,value){
                if(key.approvedBy !='Y'){
                    if(val)
                        key['delete'] = true;
                    else
                        key['delete'] = false;
                } 
            });
        }
        
        $scope.selectcheck=function(bookingRequest){
            if(!bookingRequest['delete']){
                $scope.select = false;
            }
        }
});
app.service("bookingDeleteService",function($http,$q){
    var totalBookingData = [];
    
   this.deleteBookingRequest = function(bookingHandson,index,amount){
       var data = bookingHandson.getData();
      var deleteList = [];
       for(var i=index;i<index+amount;i++){
           if(data[i].approvedBy != 'Y'){
               deleteList.push(data[i]);    
           }
           else{
               deleteList = [];
           }
       }
       console.log(deleteList);
       return deleteList;
   }

    this.filterPolPodBased = function(bookingHandson,selectedPol,selectedPod,$filter){
        if(totalBookingData.length ==0){
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        var data = angular.copy(totalBookingData);
        if(selectedPol.length>0 && selectedPod !=null && selectedPol !="" && selectedPod !=""){
            var filteredList = $filter('filter')(data, { pol: selectedPol,pod: selectedPod }, true);
            if(filteredList.length > 0){
                bookingHandson.loadData(filteredList);
            }else{
                bookingHandson.loadData([]);
            }
        } 
        else if(selectedPol.length>0  && selectedPol !="" ){
            var polLs = [];
            for(var pol in selectedPol){
                var polBasedFilteredList =  $filter('filter')(data, { pol: selectedPol[pol] }, true);
                if(polBasedFilteredList!=undefined){polLs =polLs.concat(polBasedFilteredList);}
            }
           if(polLs.length > 0 ){
               bookingHandson.loadData(polLs);
           }else{
               bookingHandson.loadData([]);
           }
           
       }
       else if(selectedPod !=null && selectedPod !=""){
        var podBasedFilteredList = $filter('filter')(data, { pod: selectedPod }, true);
           if(podBasedFilteredList.length > 0){
               bookingHandson.loadData(podBasedFilteredList);
           }else{
               bookingHandson.loadData([]);
           }
       }
    }
    
   this.initBookingTotalData = function(bookingHandson){
       totalBookingData = angular.copy(bookingHandson.getData());
   } 
   this.getPolBasedBookings = function(bookingFilter){
       var bookingData = $q.defer();
       $http.post('booking/request/polBasedVoyage', bookingFilter).success(function(bookResultBean) {
           if (bookResultBean.success = true) {
               bookingData.resolve(bookResultBean);
           } else {
               bookingData.reject;
           }
       }).error(function(data) {
           bookingData.reject;
       });
       return bookingData.promise;
   }
   this.getBookingVessel = function(bookingFilter){
       var bookingData = $q.defer();
       $http.post('booking/request/getVslVoy?bookReqId='+bookingFilter).success(function(bookResultBean) {
           if (bookResultBean.success = true) {
               bookingData.resolve(bookResultBean);
           } else {
               bookingData.reject;
           }
       }).error(function(data) {
           bookingData.reject;
       });
       return bookingData.promise;
   }

});