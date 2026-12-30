app.controller('FAQCtrl', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties,$controller) {


    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.getCBPaymentListUtil = function(limit, offset) {
      var start = new Date().getTime();
        var url = 'app/feederhelp/faqlist?formCode=' + $('#faq_form_code_id').val();
        $http.get(url).success(function(data) {
            if (data.success == true) {
                if (utilsService.isUndefinedOrNull(data.lFeederHelpBean)) {
                    console.log("data.lHelpBean::::::::::::::ragsthala::::::::::::::::::::::::::::::::");
                    console.log(data.lFeederHelpBean);
                    $scope.showEmptyLabel = true;
                } else {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lFeederHelpBean);
                }
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.getCBPaymentListUtil();
    
    
    
    $scope.addFAQRow = function(tables) {
        var len = tables.length;
        var table = {
                select : '', faqSlNo:'', faqQuestion : '', faqAnswer:'',
            };
        
        tables.push(table);
      };

      //remove Row
      $scope.removeFAQRow = function(table) {
          debugger;
          $scope.tablerow = [];
          angular.forEach(table, function(row, index) {
              var check = row.select;// $('#section' + index + ':checked').val();
              console.log(index);
              if (check == undefined || check == "") {
                  $scope.tablerow.push(row);
              }
          });
          $scope.rowCollection = $scope.tablerow;
      };
    
      $scope.update = function(faqObj) {
         console.log(faqObj);
         if(faqObj.faqSlNo==""){
             $http.post('app/feederhelp/saveFaq', faqObj).success(function(result) {
                 if(result) {
                     logger.logSuccess("Saved successfully!");
                     $state.reload();
                 } else {
                     logger.logError("Unable to Save.Please try again!..");
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
         }else{
             $http.post('app/feederhelp/updateFaq', faqObj).success(function(result) {
                 if(result) {
                     logger.logSuccess("Updated successfully!");
                     $state.reload();
                 } else {
                     logger.logError("Unable to Update.Please try again!..");
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
         }
           
      };
      

      $scope.deleteFaq = function(faqObj) {
          if(faqObj.faqSlNo!=""){
              ngDialog.close();
              ngDialog.open({
                  template : 'deleteModal',
                  scope :$scope,
                  controller: $controller('FAQDeleteCtrl', {
                      $scope: $scope,
                      $state: $state,
                      $faqSlNo: faqObj.faqSlNo
                  })
              });
          }
             
      };
      
    
  $scope.faqView = function(){
        ngDialog.close();
        ngDialog.open({
            template : 'faqModal',
            scope : $scope,
            controller : $controller('faqDocCtrl', {
                $scope : $scope
            })
        });
    }
});
app.controller('faqDocCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('FAQDeleteCtrl', function($scope, $state, $http, ngDialog, logger, $location,$faqSlNo) {
    $scope.DeleteConfirm = function(){
        $http.get('app/feederhelp/deleteFaq?faqSlNo='+$faqSlNo).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.faqSlNo !== $faqSlNo;
                });
                $state.reload();
                ngDialog.close();
            }else{
                logger.logError("Unable to Delete");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
       
    }
    $scope.closeDialog = function() {
        ngDialog.close();
    };
});
