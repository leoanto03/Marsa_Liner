'use strict';

app.value('quickRepeatList', {});

app.directive('quickNgRepeat',
['$parse', '$animate', 'quickRepeatList', function($parse, $animate, quick_repeat_list) {
  var NG_REMOVED = '$$NG_REMOVED';
  var ngRepeatMinErr = 'err';
  var uid = ['0', '0', '0'];
  var list_id = (function(){
    var i = 0;
    return function(){
      return 'list_' + (++i);
    };
  }());

  function hashKey(obj) {
    var objType = typeof obj,
        key;

    if (objType == 'object' && obj !== null) {
      if (typeof (key = obj.$$hashKey) == 'function') {
        // must invoke on object to keep the right this
        key = obj.$$hashKey();
      } else if (key === undefined) {
        key = obj.$$hashKey = nextUid();
      }
    } else {
      key = obj;
    }

    return objType + ':' + key;
  };

  function isWindow(obj) {
    return obj && obj.document && obj.location && obj.alert && obj.setInterval;
  };

  function nextUid() {
    var index = uid.length;
    var digit;

    while(index) {
      index--;
      digit = uid[index].charCodeAt(0);
      if (digit == 57 /*'9'*/) {
        uid[index] = 'A';
        return uid.join('');
      }
      if (digit == 90  /*'Z'*/) {
        uid[index] = '0';
      } else {
        uid[index] = String.fromCharCode(digit + 1);
        return uid.join('');
      }
    }
    uid.unshift('0');
    return uid.join('');
  };

  function isArrayLike(obj) {
    if (obj == null || isWindow(obj)) {
      return false;
    }

    var length = obj.length;

    if (obj.nodeType === 1 && length) {
      return true;
    }

    return angular.isArray(obj) || !angular.isFunction(obj) && (
      length === 0 || typeof length === "number" && length > 0 && (length - 1) in obj
    );
  };


  return {
    transclude: 'element',
    priority: 1000,
    terminal: true,
    compile: function(element, attr, linker) {
      return function($scope, $element, $attr){
        var expression = $attr.quickNgRepeat;
        var match = expression.match(/^\s*(.+)\s+in\s+(.*?)\s*(\s+track\s+by\s+(.+)\s*)?$/),
          trackByExp, trackByExpGetter, trackByIdFn, trackByIdArrayFn, trackByIdObjFn, lhs, rhs, valueIdentifier, keyIdentifier,
          hashFnLocals = {$id: hashKey};

        if (!match) {
          throw ngRepeatMinErr('iexp', "Expected expression in form of '_item_ in _collection_[ track by _id_]' but got '{0}'.",
            expression);
        }

        lhs = match[1];
        rhs = match[2];
        trackByExp = match[4];

        if (trackByExp) {
          trackByExpGetter = $parse(trackByExp);
          trackByIdFn = function(key, value, index) {
            // assign key, value, and $index to the locals so that they can be used in hash functions
            if (keyIdentifier) hashFnLocals[keyIdentifier] = key;
            hashFnLocals[valueIdentifier] = value;
            hashFnLocals.$index = index;
            return trackByExpGetter($scope, hashFnLocals);
          };
        } else {
          trackByIdArrayFn = function(key, value) {
            return hashKey(value);
          }
          trackByIdObjFn = function(key) {
            return key;
          }
        }

        match = lhs.match(/^(?:([\$\w]+)|\(([\$\w]+)\s*,\s*([\$\w]+)\))$/);
        if (!match) {
          throw ngRepeatMinErr('iidexp', "'_item_' in '_item_ in _collection_' should be an identifier or '(_key_, _value_)' expression, but got '{0}'.",
                                                                    lhs);
        }
        valueIdentifier = match[3] || match[1];
        keyIdentifier = match[2];

        // Store a list of elements from previous run. This is a hash where key is the item from the
        // iterator, and the value is objects with following properties.
        //   - scope: bound scope
        //   - element: previous element.
        //   - index: position
        var lastBlockMap = {};

        var list_name = $attr.quickRepeatList || list_id();

        //watch props
        $scope.$watch(rhs, quick_repeat_list[list_name] = function(collection){
          var index, length,
              previousNode = $element[0],     // current position of the node
              nextNode,
              // Same as lastBlockMap but it has the current state. It will become the
              // lastBlockMap on the next iteration.
              nextBlockMap = {},
              arrayLength,
              childScope,
              key, value, // key/value of iteration
              trackById,
              collectionKeys,
              block,       // last object information {scope, element, id}
              nextBlockOrder = [];


          if (isArrayLike(collection)) {
            collectionKeys = collection;
            trackByIdFn = trackByIdFn || trackByIdArrayFn;
          } else {
            trackByIdFn = trackByIdFn || trackByIdObjFn;
            // if object, extract keys, sort them and use to determine order of iteration over obj props
            collectionKeys = [];
            for (key in collection) {
              if (collection.hasOwnProperty(key) && key.charAt(0) != '$') {
                collectionKeys.push(key);
              }
            }
            collectionKeys.sort();
          }

          arrayLength = collectionKeys.length;

          // locate existing items
          length = nextBlockOrder.length = collectionKeys.length;
          for(index = 0; index < length; index++) {
           key = (collection === collectionKeys) ? index : collectionKeys[index];
           value = collection[key];
           trackById = trackByIdFn(key, value, index);
           if(lastBlockMap.hasOwnProperty(trackById)) {
             block = lastBlockMap[trackById]
             delete lastBlockMap[trackById];
             nextBlockMap[trackById] = block;
             nextBlockOrder[index] = block;
           } else if (nextBlockMap.hasOwnProperty(trackById)) {
             // restore lastBlockMap
             angular.forEach(nextBlockOrder, function(block) {
               if (block && block.startNode) lastBlockMap[block.id] = block;
             });
             // This is a duplicate and we need to throw an error
             throw ngRepeatMinErr('dupes', "Duplicates in a repeater are not allowed. Use 'track by' expression to specify unique keys. Repeater: {0}, Duplicate key: {1}",
                                                                                                                                                    expression,       trackById);
           } else {
             // new never before seen block
             nextBlockOrder[index] = { id: trackById };
             nextBlockMap[trackById] = false;
           }
         }

          // remove existing items
          for (key in lastBlockMap) {
            if (lastBlockMap.hasOwnProperty(key)) {
              block = lastBlockMap[key];
              $animate.leave(block.elements);
              angular.forEach(block.elements, function(element) { element[NG_REMOVED] = true});
              block.scope.$destroy();
            }
          }

          // we are not using forEach for perf reasons (trying to avoid #call)
          for (index = 0, length = collectionKeys.length; index < length; index++) {
            key = (collection === collectionKeys) ? index : collectionKeys[index];
            value = collection[key];
            block = nextBlockOrder[index];

            if (block.startNode) {
              // if we have already seen this object, then we need to reuse the
              // associated scope/element
              childScope = block.scope;

              nextNode = previousNode;
              do {
                nextNode = nextNode.nextSibling;
              } while(nextNode && nextNode[NG_REMOVED]);

              if (block.startNode == nextNode) {
                // do nothing
              } else {
                // existing item which got moved
                $animate.move(block.elements, null, angular.element(previousNode));
              }
              previousNode = block.endNode;
            } else {
              // new item which we don't know about
              childScope = $scope.$new();
            }

            childScope[valueIdentifier] = value;
            if (keyIdentifier) childScope[keyIdentifier] = key;
            childScope.$index = index;
            childScope.$first = (index === 0);
            childScope.$last = (index === (arrayLength - 1));
            childScope.$middle = !(childScope.$first || childScope.$last);
            childScope.$odd = !(childScope.$even = index%2==0);

            if (!block.startNode) {
              linker(childScope, function(clone) {
                $animate.enter(clone, null, angular.element(previousNode));
                previousNode = clone;
                block.scope = childScope;
                block.startNode = clone[0];
                block.elements = clone;
                block.endNode = clone[clone.length - 1];
                nextBlockMap[block.id] = block;
              });

              if (childScope.$$phase !== '$digest'){
                childScope.$digest();
              }
            }
          }
          lastBlockMap = nextBlockMap;
        });
      };
    }
  };
}]

);

app.controller('portmsgCtrl', function($scope,$interval,validationService,toaster, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {

	$scope.port = '';
	$scope.vessel = [];
	$scope.portmsg = {
		voyage : '',
		vessel : '',
		pol : '',
		pod : '',
		containerNo : ''
	}

	$scope.search = {}
	$scope.queryBy = 'mlo'
	$scope.dmlo = '';
	$scope.dftmlo = '';
	$scope.slot = '';
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.portList = [];

	$scope.changeSearch = function(queryBy) {
		$scope.search = {};

	}

	$scope.reset = function() {
		$scope.portmsg = {
			voyage : '',
			vessel : '',
			pol : '',
			pod : '',
			containerNo : ''
		}
		$scope.rowdata = [];
	}
	$scope.dropdown = function() {
	    //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });

		$http.get('app/portmsg/slot').success(function(datas) {
			$scope.slotList = datas.commonUtilityBean;
		}).error(function(data) {

		});
		

        $http.get('app/portmsg/portnetMloData').success(function(datas) {
            $scope.mloList = datas.lPortMsgBean;
        }).error(function(data) {

        });
		
		
	}
	$scope.dropdown();

	$scope.$watch('portmsg.vessel', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
				$scope.voyageList = datas;

			}).error(function(data) {

			});
		} else {
			$scope.portmsg.voyage = '';
			$scope.voyageList = [];
			$scope.portmsg.pol = '';
			$scope.portmsg.pod = '';
			$scope.portList = [];
		}
	});

	$scope.$watch('portmsg.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.post('app/portmsg/voyageport', newValue).success(function(datas) {
				$scope.portList = datas.commonUtilityBean;

			}).error(function(data) {

			});
		} else {
			$scope.portmsg.pol = '';
			$scope.portmsg.pod = '';
			$scope.portList = [];
		}
	});

	$scope.rowdata = [];
	$scope.mloList = [];
	$scope.slotList = [];
	$scope.display_limit=200;
	  $interval(function(){
	      if ($scope.display_limit <= $scope.rowdata.length) {
	         
	            $scope.display_limit += 200;
	            logger.logError("Data loading please wait");
	            
	            if($scope.display_limit >= $scope.rowdata.length){
	               alert("Data is loaded successfully.")
	              logger.logSuccess("Data is loaded successfully.")
	                $('#save').attr('disabled',false);
	            }
	        }
	     
	    
	    },1000);
	 /* $scope.increaseLimit=function(){
	      if ($scope.display_limit <= $scope.rowdata.length) {
              $scope.display_limit += 100;
          }
	      if($scope.display_limit == $scope.rowdata.length){
              $('#save').attr('disabled',true);
          }
	  }*/
	  
	$scope.submitfun = function(portmsg) {
	    $('#save').attr('disabled',true);
		$http.post('app/portmsg/searchData', portmsg).success(function(datas) {
		  //  alert('PortNetDa');
		    console.log(datas.lPortMsgBean);
			$scope.rowdata = datas.lPortMsgBean;
			
			if($scope.display_limit >= $scope.rowdata.length){
                //alert("Data is loaded successfully.")
              // logger.logSuccess("Data is loaded successfully.")
                 $('#save').attr('disabled',false);
             }
			
		//	$scope.mloList = datas.lPortMsgBean[0].mloList

		}).error(function(data) {

		});
	}
	 $scope.hideAddIcon = true;
	    $scope.hideUploadIcon = true;
	    $scope.hideEditIcon = true;
	    $scope.hideBreadcrumb = true;   
	    $scope.showEmptyLabel = false;
    $scope.submit =function(){
        if (new validationService().checkFormValidity($scope.portmsgform)) {
            $scope.submitfun($scope.portmsg);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.portmsgform.$validationSummary), 5500, 'trustedHtml');
        }
    }
    
	$scope.submitForm = function(form,valid) {

     /*   if (new validationService().checkFormValidity($scope.portmsgform)) {
           // $scope.savefun($scope.portmsg);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.portmsgform.$validationSummary), 5500, 'trustedHtml');
        }
    
		
		*/
	    
	    $scope.search = {}
	    var msg="";
	    var invaild=false;
	    var alertCheck =false;
	    for(var i=0;i<$scope.rowdata.length;i++)
	        {
	        var list=$scope.rowdata[i];
	        if(list.ftMlo == '' || list.ftMlo == undefined || list.ftMlo == null || list.ftMlo == 'null'){
                var idx=i+1;
                msg = msg +"<li>Row :"+ idx+ " FTMLO is Empty.Please add FTMLO</li>"
                $scope.colorforinvalid="border-color: #a94442;";
                invaild=true;
            }
	        if(list.ftMlo != list.mlo ){
	            alertCheck=true;
	        }
	        }
	    
	    if(invaild){
	        logger.logError(msg);
	    }else{

            var isValid=true;
            var obj = $filter('filter')($scope.rowdata, {
                og : 'Y'
            });
            if(obj !=undefined && obj.length>0){
                angular.forEach(obj, function(list, index) {
                  if(Number(list.slotLoss) ==0)  {
                     
                     // isValid=false;
                     
                      
                  }
                });
            }
            
            if(alertCheck == true){
                $scope.view = "MLO Mapping to be found different from MLO! Do you want to reselect ?"
                    ngDialog.openConfirm({template : 'minvesselselect' ,  preCloseCallback : 'preCloseCallbackOnScope',
                        scope : $scope}).then(function() {
                            if(isValid == true){
                                $scope.input = {
                                    objPortMsgBean : $scope.portmsg,
                                    lPortMsgBean : $scope.rowdata
                                }
                                $http.post('app/portmsg/save', $scope.input).success(function(datas) {

                                    if (datas.success == true) {
                                        logger.logSuccess("Data Saved Successfully");
                                        $scope.rowdata = [];
                                    } else {
                                        logger.logError("Unable save data");
                                        
                                    }

                                }).error(function(data) {

                                });
                                }else{
                                    logger.logError("If OG is 'Y' then Slotloss should be greater than 0 .Please add slot loss value");
                                }
                    });
            }else{
                if(isValid == true){
                    $scope.input = {
                        objPortMsgBean : $scope.portmsg,
                        lPortMsgBean : $scope.rowdata
                    }
                    $http.post('app/portmsg/save', $scope.input).success(function(datas) {

                        if (datas.success == true) {
                            logger.logSuccess("Data Saved Successfully");
                            $scope.rowdata = [];
                        } else {
                            logger.logError("Unable save data");
                            
                        }

                    }).error(function(data) {

                    });
                    }else{
                        logger.logError("If OG is 'Y' then Slotloss should be greater than 0 .Please add slot loss value");
                    }
            }
            
	    }
	    
	/*    if (!valid) {
	      // 
	        var msg="";
	        

			if (form.ftMlo.$invalid) {
				logger.logError("FTMLO is Empty.Please add FTMLO");
				$scope.colorforinvalid="border-color: #a94442;";

			}else{
			    angular.forEach($scope.rowdata, function(list, index) {
			        if(list.ftMlo == '' || list.ftMlo == undefined || list.ftMlo == null || list.ftMlo == 'null'){
			            var idx=index+1;
			            msg = msg +"<li>Row :"+ idx+ " FTMLO is Empty.Please add FTMLO</li>"
			            $scope.colorforinvalid="border-color: #a94442;";
			            return false;
			        }
			    });
			}
			if(msg !='' && msg !=undefined ){
			    logger.logError(msg);
                
			}
	       // });
		

		} else {
		    var isValid=true;
            var obj = $filter('filter')($scope.rowdata, {
                og : 'Y'
            });
            if(obj !=undefined && obj.length>0){
                angular.forEach(obj, function(list, index) {
                  if(Number(list.slotLoss) ==0)  {
                     
                     // isValid=false;
                     
                      
                  }
                });
            }
            if(isValid == true){
			$scope.input = {
				objPortMsgBean : $scope.portmsg,
				lPortMsgBean : $scope.rowdata
			}
			$http.post('app/portmsg/save', $scope.input).success(function(datas) {

				if (datas.success == true) {
					logger.logSuccess("Data Save Successfully");
					$scope.rowdata = [];
				} else {
					logger.logError("Unable save data");
					
				}

			}).error(function(data) {

			});
            }else{
                logger.logError("If OG is 'Y' then Slotloss should be greater than 0 .Please add slot loss value");
            }

		}*/
	}
});
