<div class="wrapper-md">
<!--   <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">-->
 <div class="panel panel-default panel-default-form"  st-table="displayedCollection" st-safe-src="rowCollection">
 <%@include file="/views/layout/panel-header-form.jsp"%>  
  
   <div class="panel-body" >
   <!--  div divide-->  
    <div class="row" style="border:0px solid Red" >
      <div class=" col-lg-12" style="border:0px solid Red">
      <!--  First column -->
         <div class="col-lg-4" style="border:0px solid green">
       <!-- P.O Number -->
      <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
         LPO Number
        
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
                     {{lpoData.lpoNo}}
                  
   </div>
        </div>
             <!--Vessel -->    
         
      <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right; clear:both" >
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
         Vessel
        
         </label>
         </div>
          <div style="float:left;margin-top:0px;">
          {{lpoData.vessel}}
   </div>
        </div>
         <!--Delivery Port -->  
           <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
         Delivery Port
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
        {{lpoData.delivery}}
   </div>
        </div>
         <!--Estimated Delivery Date -->  
          <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
        Estimated Delivery Date
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
                  {{lpoData.estdate}}
   </div>
        </div>
           <!-- Payment Terms -->  
             <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
        Payment Terms
        
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
          {{lpoData.payments}}
   </div>
        </div>
         <!-- Employee Name -->  
             <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right ;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
       Employee Name
        
         </label>
         </div>
          <div style="float:left;margin-top:2px;">
         {{lpoData.ename}}
   </div>
        </div>
        
      </div>
         <!--  2nd column -->
         <div class="col-lg-4" style="border:0px solid green">
         
         <div class="form-group">
       <label for="inputPassword" class="control-label col-md-5 text-right bold">Portage Bill Date <span style="color: red;">*</span></label>
       <div class="col-md-6" >
        <div class="input-group input-append date" id="dsm_migratedLpoDate">
         <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="lpoData.migratedLpoDate" name="Date" id="migratedLpoDate"
          validation="required" friendly-name="Migrated Bill Date"> <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span>
         </span>
        </div>
       </div>
      
      </div>
         
                    <!-- Telephone Number -->  
             <div class="form-group" style="border:0px solid Red">
          <div class="col-md-5" style="border:0px solid Red; text-align:right  ;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
            Telephone No.        
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
         {{lpoData.tnumber}}
   </div>
        </div>
        <!-- Vendor -->  
        
         <div class="form-group" style="border:0px solid Red">
           <div class="col-md-5" style="border:0px solid Red; text-align:right  ;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
       Vendor
        
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
        {{lpoData.vendor}}
   </div>
        </div>
              <!--Vendor Address -->  
             <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
       Vendor Address
        
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
        {{lpoData.vendorAddress}}
   </div>
        </div>
              <!-- Date -->  
             <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
      LPO Date
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
        {{lpoData.lpoDate}}
   </div>
        </div>
        
        <!-- Department-->  
             <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
       Department        
         </label>
         </div>
          <div style="float:left;margin-top:6px;">
  
        {{lpoData.department}}
   </div>
         </div> 
          
         </div> 
     <!--  3rd column -->
         <div class="col-lg-4" style="border:0px solid green">
        <!-- Your Reference-->  
             <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
      Your Reference
        
         </label>
         </div>
          <div style="float:left;margin-top:1px;">
         {{lpoData.reference}}
   </div>
        </div>
           <!-- Designation -->  
             <div class="form-group" style="border:0px solid Red">
                  <div class="col-md-5" style="border:0px solid Red; text-align:right; clear:both">
                     <label class="control-label bold" style="border:0px solid Red; text-align:right;">
                 Designation
        
                </label>
          </div>
            <div style="float:left;margin-top:1px;">
  
         {{lpoData.designation}}
                
   </div>
        </div>
          <!-- Email Address -->  
             <div class="form-group" style="border:0px solid Red">
                  <div class="col-md-5" style="border:0px solid Red; text-align:right; clear:both">
                     <label class="control-label bold" style="border:0px solid Red; text-align:right;">
                 Email Address
        
                </label>
          </div>
            <div style="float:left;margin-top:1px;">
  
        {{lpoData.email}}
                
   </div>
        </div>
         
           <!-- Agent -->  
             <div class="form-group" style="border:0px solid Red">
                  <div class="col-md-5" style="border:0px solid Red; text-align:right; clear:both">
                     <label class="control-label bold" style="border:0px solid Red; text-align:right;">
                 Agent
        
                </label>
          </div>
            <div style="float:left;margin-top:1px;">
  
       {{lpoData.agent}}
                
   </div>
        </div>
        <!-- Agent Address -->  
             <div class="form-group" style="border:0px solid Red">
                  <div class="col-md-5" style="border:0px solid Red; text-align:right; clear:both">
                     <label class="control-label bold" style="border:0px solid Red; text-align:right;">
                 Agent Address
        
                </label>
          </div>
            <div style="float:left;margin-top:1px;">
  
        {{lpoData.agentAddress}}
                
   </div>
        </div>
        
        <div class="form-group" style="border:0px solid Red">
      <div class="col-md-5" style="border:0px solid Red; text-align:right;clear:both">
         <label class="control-label bold" style="border:0px solid Red; text-align:right">
      Due Date        
         </label>
         </div>
          <div style="float:left;margin-top:6px;">
         {{lpoData.duedate}}
   </div>
         </div> 
   </div>
    </div>
    </div>
     <div class="row" style="border:0px solid Red" >
     <div class="table-responsive " style="border:0px solid red">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red" style="border:0px solid red">
     <thead class="dataTables-Main-Head">
      <tr>
      <th  st-sort="item">Item Ref. Code</th>
      <th  st-sort="product">Product Description</th>
      <th  st-sort="packing">Packing</th>
      <th  st-sort="orderQty">Order Quantity</th>
      <th  st-sort="unitPrice">Unit Price</th>
      <th  st-sort="discountPercent">Discount %</th>
      <th  st-sort="cost">Total Cost</th>
     </thead>
      <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="lpo_cls">
         <td class="sorting width_15">{{objItem.item}}</td>
         <td class="sorting width_28">{{objItem.product}}</td>
         <td class="sorting width_13">{{objItem.packing}}</td>
         <td class="sorting width_15 text-right">{{objItem.orderQty}}</td>
         <td class="sorting width_13 text-right">{{objItem.unitPrice}}</td>
         <td class="sorting width_13 text-right">{{objItem.discountPercent}}</td>
         <td class="sorting width_13 text-right">{{objItem.cost | number:2}}</td>
       </tr>
       </tbody>
    </table>

   <table class="table table-striped b-t b-light  dataTable no-footer" style="border-top:1px solid #ccc" style="border:0px solid red">
       <tr> <td colspan=6><hr></td></tr>
      <tr>
        <td class="sorting width_15"></td>
        <td class="sorting width_28"></td>
        <td class="sorting width_13"></td>
        <td class="sorting width_15"></td>
        <td class="sorting width_13 bold">Total Price</td>
        <td class="sorting width_13 text-right bold"> {{lpoData.totalcost | number:3}}</td> </tr>
     <tr>
        <td class="sorting width_15"></td>
        <td class="sorting width_28"></td>
        <td class="sorting width_13"></td>
        <td class="sorting width_15"></td>
        <td class="sorting width_13 bold">Total Net Discount</td>
        <td class="sorting width_13 text-right bold">{{lpoData.netdiscount | number:3}}</td> </tr>
                 
    <tr>
       <td class="sorting width_15"></td>
       <td class="sorting width_28"></td>
       <td class="sorting width_13"></td>
       <td class="sorting width_15"></td>
       <td class="sorting width_13 bold"> Net Total</td>
       <td class="sorting width_13 text-right bold">  {{lpoData.netdiscountToal | number:3}}</td> </tr>
 </table>
    </div>
    </div>
    <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
            <div class="content">
              <div class="form-actions">
           <div class="row">
            <div class="col-md-12">
            <security:authorize access="hasRole('${form_code}_${approve}')">
               <button class="btn btn-success" ng-click="approvePortageBill()" type="button" ng-if="operation=='approve'">
                      <i class="fa fa-save"></i> Approve Portage Bill
               </button>
               </security:authorize>         
             <button class="btn btn-danger" type="reset"
              class="btn btn-success" ng-click="cancel()">
              <i class="fa fa-close"></i> Cancel
             </button>
            </div>
           </div>
          </div><!-- /form-actions -->
         </div>
        </div>
       </div>
   
    </div>
    </div>
         
         
       
      
 