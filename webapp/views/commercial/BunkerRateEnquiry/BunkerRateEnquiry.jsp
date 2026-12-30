<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"></th>
       <th class="sorting" st-sort="quotationId">Quotation Id</th>
       <th class="sorting" st-sort="supplierName">Supplier Name</th>
       <th class="sorting" st-sort="quotationDate">Quotation Date</th>
       <th class="sorting" st-sort="bunkerRequestNo">Bunker Request No</th>
      <!--  <th class="sorting" st-sort="fuelOil">Fuel oil</th>
       <th class="sorting" st-sort="gasOil">Gas oil</th>
       <th class="sorting" st-sort="miscellaneous">Miscellaneous</th> -->
       <th class="text-center">Action</th>
      </tr>
     </thead>
     
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection" class="bunker_type_cls">
       <td class="width_1 text-center">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="selectedTypes[]" ng-checked="selection.indexOf(objItem.quotationId) > -1" value="{{objItem.quotationId}}"
          ng-click="toggleSelection(objItem.quotationId)" class="bulk-delete">
         <i></i>
        </label>
       </td> 
        
       
       <td class="sorting width_10" ng-bind="objItem.quotationId"></td>
       <td class="sorting width_250"  ng-bind="objItem.supplierName"></td>
       <td class="sorting width_20"  ng-bind="objItem.qdate"></td>
        <td class="sorting width_15"  ng-bind="objItem.bunkerRequestNo"></td>
    <!--     <td class="sorting width_5"  ng-bind="objItem.fueloil"></td>
        <td class="sorting width_5"  ng-bind="objItem.gasoil"></td>
        <td class="sorting width_5"  ng-bind="objItem.miscellaneous"></td> -->
        <td class="sorting width_10" style="display:none" ng-bind="objItem.remarks"></td>
       <%-- <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="edit(objItem)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.quotationId,$index)"></i>
         </span>
        </security:authorize>
       </td> --%>
       
        <td class=" td-actions text-center">
        <%-- <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="edit(objItem)"></i>
         </span>
        <%-- </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
         <span>
          <i class="fa fa-trash-o text-danger-dker text"data-ng-click="deleteRow(objItem.quotationId,$index)"></i>
         </span>
         <span>
         <i class="icon-envelope red" data-ng-click="clickInvoiceMail(objItem.quotationId,$index)" style="cursor: pointer; color: gray;"></i>
         </span>
      <%--   </security:authorize> --%>
       </td>
      
     <!--   <td class="td-actions text-center width_1">
        <span class="edit-button  padding-right-5" data-ng-click="edit(objItem)" tooltip="Edit Row">
         <i class="fa  fa-pencil text-success text"></i>
        </span>
        <span class="delete-button" data-ng-click="deleteRow(objItem.quotationId,$index)" tooltip="Delete Row">
         <i class="fa fa-trash-o text-danger-dker text"></i>
        </span>
       </td> -->
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="9">No Records Found</td>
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