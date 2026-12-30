<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red">
    <thead class="dataTables-Main-Head">
		<tr>
        	<th class="width_1" style="border:0px solid Red">
        		<label class="i-checks m-b-none">
         		<input type="checkbox" name="post[]">
         		<i></i>
        		</label>
       		</th>
       		<th class="sorting text-center width_10" st-sort="requestNo">Req Number</th>
       		<th class="sorting text-center width_10" st-sort="requestDate">Req Date</th>
      		<th class="sorting text-center width_10" st-sort="voyage">Voyage</th>
      		<th class="sorting text-center width_12" st-sort="requiredDate">Required Date</th>
      		<th class="sorting text-center width_12" st-sort="placeofSupply">Place of Supply</th>
	 	    <th class="sorting text-center width_20" st-sort="vesselPosition">Vessel Position</th>
        	<th class="sorting text-center width_9" st-sort="bunkerQuo">Status</th>
            <th>Change</th>
		</tr>
     </thead>
     <tbody>
     	<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="bunker_type_cls">
      		<td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       			</label>
       		</td>
	       	<td class="width_10"><a ng-click="view(objItem.requestNo)">
			             <span tooltip="{{objItem.requestNo}}" class="tool-tip-span font-blue">{{objItem.requestNo}}</span>
			         </a>
	       	</td>
	       	<td class="sorting width_10" data-ng-bind="objItem.requestDate"></td>
	       	<td class="sorting width_10" data-ng-bind="objItem.voyage"></td>
	       	<td class="sorting width_12" data-ng-bind="objItem.requiredDate"></td>
	       	<td class="sorting width_12" data-ng-bind="objItem.placeofSupply"></td>
	       	<td class="sorting width_20 text-right" data-ng-bind="objItem.vesselPosition"></td>
	       	<td class="sorting width_9" data-ng-bind="objItem.bunkerQuo"></td>	       	
	      	<td>
			    <button class="btn btn-info" style="button-color:blue" data-ng-if="objItem.bunkerApp == 'Approve'" data-ng-click="unLock(objItem.requestNo)" type="submit">
			    	Un Lock
			    </button>
		       	<button class="btn btn-info" data-ng-if="objItem.bunkerApp != 'Approve'" data-ng-click="arrReq(objItem.requestNo)" type="submit">
		       		Approve		
		       	</button>
	      	</td>       
      	</tr>
      	<tr x-ng-show="showEmptyLabel">
       		<td colspan="6">No Records Found</td>
      	</tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">    
   		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>					
  </div>
 </div>
</div>
