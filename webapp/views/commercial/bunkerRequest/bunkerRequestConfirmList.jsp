<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
 <div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%-- <%@include file="/views/layout/panel-header.jsp"%>
 --%>  <input type="hidden" value="F0128" id="form_code_id">
    <input type="text" st-search="" class="form-control  input-sm p-tb-10 bg-white rounded padder" placeholder="Search" style="width: 226px;float: right;">
 <br></br>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
   
   <div class="panel-body">
						
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
        <th class="width_1" style="border:0px solid Red">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting " st-sort="requestNo">Req Number</th>
       <th class="sorting " st-sort="requestDate">Req Date</th>
      <th class="sorting " st-sort="voyage">Voyage</th>
      <th class="sorting " st-sort="requiredDate">Required Date</th>
      <th class="sorting " st-sort="placeofSupply">Place of Supply</th>
      
       <th class="sorting " st-sort="vesselPosition">Vessel Position</th>
        <th class="sorting " st-sort="vesselPosition">Status</th>
             <th>Action</th>
             <!-- <th>Change</th> -->
             
            
      </tr>
     </thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="bunker_type_cls">
      <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
<!--        <td class="sorting width_10">{{objItem.requestNo}}</td> -->
       <td><a ng-click="view(objItem.requestNo)">
		             <span tooltip="{{objItem.requestNo}}" class="tool-tip-span font-blue">{{objItem.requestNo}}</span>
		         </a>
       </td>
       <td class="sorting width_10">{{objItem.requestDate}}</td>
       <td class="sorting width_10">{{objItem.voyage}}</td>
       <td class="sorting width_10">{{objItem.requiredDate}}</td>
       <td class="sorting width_12">{{objItem.placeofSupply}}</td>
       <td class="sorting width_20">{{objItem.vesselPosition}}</td>
       <td class="sorting width_9">{{objItem.bunkerQuo}} </td>
      
      <!--  <td class="td-actions text-center width_7" style="border:0px solid Red"> -->
      
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('F0128_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editBunker(objItem.requestNo,objItem.bunkerApp)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('F0128_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.requestNo,$index)"></i>
         </span>
        </security:authorize>
         <security:authorize access="hasRole('F0128_${approve}')">
         <span data-ng-if="objItem.aproveMail === 'N' "  tooltip="Approve" class="tool-tip-span font-green padding-right-8 ng-scope " data-ng-click="approveBunker(objItem.requestNo,$index)">
		      <i class="fa fa-check-square-o  text" style="color: #10DA10;"></i>
		 </span>
        </security:authorize>
       </td>
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
        <div class="form-actions">
	     <div class="row">
	      <div class="col-md-12">
	          <button class="btn btn-danger" ng-click="cancelConfirm()" type="button">
	           <i class="fa fa-close"></i>
	           Cancel
	          </button>
	      </div>
	     </div>
	    </div>
  
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>					
  </div>
 </div>
 </div>
</div>
