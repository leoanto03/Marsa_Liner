<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%@include file="/views/layout/panel-header.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id" />
  <div class="panel-body float-left padding-0">
  
    <div class="table-responsive " style="border:0px solid red">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red" style="border:0px solid red">
     <thead class="dataTables-Main-Head">
      <tr>
        <th class="width_1" style="border:0px solid Red">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
        
         <th class="sorting " st-sort="lpoNo">LPO Number</th>
       <th class="sorting " st-sort="lpoDate">LPO Date</th>
      <th class="sorting " st-sort="vessel">Vessel</th>
      <th class="sorting " st-sort="department">Department</th>
      <th class="sorting " st-sort="delivery">Delivery Port</th>
     
      <th class="sorting " st-sort="duedate">Due Date</th>
       <th class="sorting " st-sort="deliverydate">Est. Delivery Date</th>
        <th class="sorting " st-sort="suplier">Supplier</th>
        </tr>
     </thead>
      <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="lpo_cls">
      <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
    
           <td class="sorting width_10">
       <a href="#/lpo/view/{{objItem.lpoNo}}">
         <span tooltip="{{objItem.lpoNo}}" class="tool-tip-span font-blue">{{objItem.lpoNo}}</span>
        </a>
       </td>
         <td class="sorting width_8">{{objItem.lpoDate}}</td>
          <td class="sorting width_10">{{objItem.vessel}}</td>
           <td class="sorting width_10">{{objItem.department}}</td>
             <td class="sorting width_10">{{objItem.delivery}}</td>
               <td class="sorting width_8">{{objItem.deliverydate}}</td>
                <td class="sorting width_8">{{objItem.deliverydate}}</td>
                  <td class="sorting width_16">{{objItem.suplier}}</td>
       </tr>
       <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
       </tbody>
    </table>
     <footer class="panel-footer">
      
  
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
    </div>
  
  </div>
  </div>
  </div>