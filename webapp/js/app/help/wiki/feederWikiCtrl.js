app.controller('wikiCtrl',  function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties,$controller) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.isAdd=true;
    $scope.isDelete=true;
    $scope.isUpload=true;
    
    $scope.getWikiListUtil = function(limit, offset) {
      var start = new Date().getTime();
        var url = 'app/feederhelp/wikilist?formCode=' + $('#wiki_form_code_id').val();
        $http.get(url).success(function(data) {
            if (data.success == true) {
                if (utilsService.isUndefinedOrNull(data.lFeederWikiBean)) {
                    console.log("data.lFeederWikiBean::::::Wiki::::::::ragsthala::::::::::::::::::::::::::::::::");
                    console.log(data.lFeederWikiBean);
                    $scope.showEmptyLabel = true;
                } else {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lFeederWikiBean);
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
    $scope.getWikiListUtil();
   
    
    $scope.addWIKIRow = function(tables) {
        var len = tables.length;
        var table = {
            select : '', wikiSlNo:'', wikiTitle : '', wikiAnswer:'', wikiReplyComments:''
        };
        tables.push(table);
      };

      //remove Row
      $scope.removeWIKIRow = function(table) {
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
    
      $scope.updateWiki = function(wikiObj) {
         console.log(wikiObj);
         if(wikiObj.wikiSlNo==""){
             $http.post('app/feederhelp/saveWiki', wikiObj).success(function(result) {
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
             $http.post('app/feederhelp/updateWiki', wikiObj).success(function(result) {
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
      
      
      /**
       * Show Reply
       */
      $scope.replyWiki=function(objListItem,index){
          console.log(objListItem);
      }
      /**
       * Hide Reply
       */
      $scope.hideReplyWiki= function(wikiSlNo,index){
          $("#showComments"+index).css('display','none');
      }
      
      $scope.sendReplyWiki = function(objListItem,trIndex){
          console.log(objListItem);
          if(objListItem.wikiReplyComments!=""){
              $http.post('app/feederhelp/sendReplyWiki', objListItem).success(function(result) {
                  if(result) {
                      logger.logSuccess("Updated Reply Comment successfully!");
                      $state.reload();
                  } else {
                      logger.logError("Unable to Update Reply Comment.Please try again..!");
                  }
              }).error(function(result) {
                  console.log("data" + result);
              });
          }else{
              logger.logError("Please Enter Reply Comment..!");
          }
      }
      
      $scope.deleteWiki = function(wikiObj) {
          if(wikiObj.wikiSlNo!=""){
              ngDialog.close();
              ngDialog.open({
                  template : 'deleteModal',
                  scope :$scope,
                  controller: $controller('WIKIDeleteCtrl', {
                      $scope: $scope,
                      $state: $state,
                      $wikiSlNo: wikiObj.wikiSlNo
                  })
              });
          }
      };
      $scope.faqView = function(){
            ngDialog.close();
            ngDialog.open({
                template : 'wikiModal',
                scope : $scope,
                controller : $controller('wikiDocCtrl', {
                    $scope : $scope
                })
            });
        }
});
app.controller('wikiDocCtrl', function($scope, $http, ngDialog, logger, $location) {
    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('WIKIDeleteCtrl', function($scope,$state, $http, ngDialog, logger, $location,$wikiSlNo) {

    $scope.DeleteConfirm = function(){
        $http.get('app/feederhelp/deleteWiki?wikiSlNo='+$wikiSlNo).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.wikiSlNo !== $wikiSlNo;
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
