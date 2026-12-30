'use strict';

/* Controllers */
app.controller('TodoCtrl',  function($scope,toaster, $rootScope, $http, $location,$interval, logger, utilsService, $state,
        sharedProperties, $window,$notification ,$timeout, validationService) {
    $scope.rowCollectionToDO=[];/*{
            mailScheduleId:'',
            mailSubject:''
    };*/
    $scope.showDone=false;
    $scope.mailCount = 0;
    $scope.getScheduleMailLog=function(){
        $http.post('app/dashboard/getScheduleMailLog').success(function(datas){
            if(datas.success){
          //  if($scope.rowCollectionToDO.length != datas.scheduleMailLogList.length){
                   $scope.mailCount = datas.mailCount;
                   $scope.rowCollectionToDO =datas.scheduleMailLogList;
                   
            //   }
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    //$scope.getScheduleMailLog();
    
    
    
//    $scope.getUserTodoList = function () {
//        $http.get('app/dashboard/getUserTodoList')
//            .success(function (datas) {
//                if (datas.toDoList) {
//                    $scope.rowCollectionToDO = datas.toDoList;
//                    $scope.mailCount = datas.count;
//                }
//            })
//            .error(function () {
//                logger.logError("Error");
//            });
//    };
//    
//    $scope.getUserTodoList();

    $scope.showDone=false;
    $scope.bunkerPOCount = 0;
    $scope.bunkerPOCheck = false;
    $scope.bunkerPOMessage = '';
    $scope.getbunkerPOpendingApproval=function(){
        $http.post('app/dashboard/getBunkerPOpendingApproval').success(function(datas){
            $scope.bunkerPOCheck = datas.success;
            if(datas.success){
                $scope.bunkerPOCount = datas.mailCount;
                $scope.bunkerPOMessage = datas.message;
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    $scope.getbunkerPOpendingApproval();
    $scope.goToBunkerPOScreen= function(){
        $state.go("app.commercial.purchaseOrderSurveyor.list");
    };
        
    $timeout(function() {
        $rootScope.$broadcast('rebuild:me');
    }, 100);
    $scope.showUser = function(data){
        if(data.isSelect){
            data.isSelect = false;
        }else{
            data.isSelect = true;
        }
    };
    $scope.selectedRow=[];
    $scope.saveAction= function(rowCollectionToDO){
      angular.forEach(rowCollectionToDO,function(row,index){
          if(row.isSelect){
              $scope.selectedRow.push(row);
          }
      });
      $http.post('app/dashboard/saveUserToDo',$scope.selectedRow).success(function(datas){
          console.log(datas);
          if(datas){
              angular.element('#todo').trigger('click');
              $scope.getScheduleMailLog();
          }
      }).error(function(datas){
          logger.logError("Error");
      });
      };
      $scope.closeToDo = function () {
    	    angular.element('#todo-list').removeClass('active');
    	};

   
    $scope.$watch('mailCount',function(){
        if($scope.mailCount > 0){
            $notification.info("You have "+$scope.mailCount+" new Notification","Please click to see new messages.");
            $scope.mailCount = 0;  
        }
    });
    
    $scope.$watch('rowCollectionToDO',function(){
        $timeout(function() {
        $scope.calcOffset(event);
        },100);
   });
   
    $scope.calcOffset = function(ev){
        var elementFind = angular.element("#todo-list");
        $scope.style = { 
                top:3-(elementFind[0].offsetHeight)+'px', 
                right:-elementFind[0].offsetWidth+'px' 
              };
    };
    
    $interval(function(){
        $scope.getScheduleMailLog();
   },60000);
    
    
});

$('body').on("click",function( event ){
            if (angular.element('#todo-list').hasClass('active') && 
                    document.readyState == 'complete' && $('.list-group').children().length > 0) {
                if($(event.target)[0].parentElement.id !='todo'){
                    angular.element('#todo').trigger('click');    
                }
                
            }
        });